package cs341hmwk2;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JTextField;

import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JButton;

public class PlayScrab {

	private JFrame frame;
	private JTextField ltrspot;
	private JTextArea wordSpot;
	private JButton wordBtn;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PlayScrab window = new PlayScrab();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Creates the application using the windowbuilder
	 * makes sure to listen for button clicks as well 
	 */
	public PlayScrab() {
		initialize();
		btnClick();
	}

	/**
	 * Initialize the contents of the frame.
	 * serves as the blueprint of our windowbuilder
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		//our textfield where we pick up our letters
		ltrspot = new JTextField();
		ltrspot.setBounds(22, 63, 118, 19);
		frame.getContentPane().add(ltrspot);
		ltrspot.setColumns(10);
		
		//text
		JLabel lblNewLabel = new JLabel("Give me 4-7 Letters for Scrabble in the box below.");
		lblNewLabel.setBounds(22, 28, 307, 13);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblTheseLettersShould = new JLabel("These letters should be lowercase with commas behind each one");
		lblTheseLettersShould.setBounds(22, 40, 320, 13);
		frame.getContentPane().add(lblTheseLettersShould);
		
		JLabel lblOnceCompleteYoull = new JLabel("Once complete, you'll see all the combinations of those letters into a word");
		lblOnceCompleteYoull.setBounds(22, 51, 347, 13);
		frame.getContentPane().add(lblOnceCompleteYoull);
		
		//this is where the words are going to go when they get made
		wordSpot = new JTextArea();
		wordSpot.setBounds(22, 92, 414, 85);
		frame.getContentPane().add(wordSpot);
		
		JLabel lblNewLabel_1 = new JLabel("Scrabble Word Maker");
		lblNewLabel_1.setBounds(22, 10, 140, 13);
		frame.getContentPane().add(lblNewLabel_1);
		
		wordBtn = new JButton("Make words");
		wordBtn.setBounds(166, 62, 109, 21);
		frame.getContentPane().add(wordBtn);
	}
	
	/**
	 * Listen for button clicks
	 */
		private void btnClick(){
			wordBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			makeWrd();
			}
			});
			}
	
		/**
		 * Method takes the letters and makes words
		 */
	private void makeWrd() {
		
		String letters = ltrspot.getText().trim(); // used to have toString()
		//this will help put our letters into the array
		int count =0;//counts letters in letters string
		for (int i=0; i<letters.length();i++) {
			if (letters.charAt(i)<=123 &&letters.charAt(i)>=96) { //checks the ascii value of current char
				//if it is a lowercase letter count goes up
				count++; 
			}
		}
		
		Font normal = wordSpot.getFont().deriveFont(12f); //this will come in handy later
		//double checks count is between 4 and 7
		if (count<4 || count >7) {
			wordSpot.setBounds(22, 92, 414, 85);
			wordSpot.setFont(normal); //this'll make sure if the font size is changed, we can always set it back to normal later
			wordSpot.setText("You must have more than 4 tiles or less than 7!! Your count is:"+count);}
		
		else {
		char [] list = new char[count];
		int listcount=0; //this will help us navigate the array in the upcoming loop
		
		//makes our list of chars
		for (int i=0; i<letters.length();i++) {
			if (letters.charAt(i)<=123 &&letters.charAt(i)>=96) {
				list[listcount]= letters.charAt(i); //adds the char 
				listcount++; //everytime a letter is added we progress in the array
			}
		}
		String text ="";
		int looper = 1;
		
		//this is the number of combinations for letters
		for (int i=1; i<=count;i++) {
		looper = looper*i;
		}
		
		//a string arraylist to store our words
		ArrayList<String> wordz = new ArrayList<>();
		
		//calling wrdloop
		wrdLoop(list,0,wordz);
		
		String output = "";
		//this will put our output into 1 string to put into textarea
		//it uses looper because looper is the amount of possiblities for words
		for (int i=0; i<looper;i++) {
			//IDEA: incorporate an if statement to make the box get bigger if the number of characters does
			if (listcount>6) {wordSpot.setFont(wordSpot.getFont().deriveFont(6f));	//will make the font really small to accomodate 7 chars
			wordSpot.setBounds(22, 92, 1500, 1085);
				if (i%60==0 &&i>0) {output+=wordz.get(i)+" \n";} //this is for cosmetic purposes (wanna make sure we can SEE the dozens of words)
				else{output+=wordz.get(i)+" ";}
		} 
			else if (listcount>4) {wordSpot.setBounds(22, 92, 1500, 1085);
			wordSpot.setFont(normal);
				if (i%33==0 &&i>0) {output+=wordz.get(i)+" \n";} 
				else{output+=wordz.get(i)+" ";}
			}
			else {wordSpot.setBounds(22, 92, 414, 85);
			wordSpot.setFont(normal);
				if (i%12==0 &&i>0) {output+=wordz.get(i)+" \n";} //basically will have 12 words per row
				else{output+=wordz.get(i)+" ";}}
		}
		
		wordSpot.setText(output);
	}
	}
	/**
	*Recursive Method used to make the words
	**/
	
	//we give the characters, an index and the string arraylist
		private void wrdLoop(char[] arr, int index, ArrayList<String> result) {
		    //this'll send us back once we're out of characters
			if (index == arr.length) {
		        result.add(new String(arr));
		        return;
		    }

			//recursion
		    for (int i = index; i < arr.length; i++) {
		        swap(arr, index, i);
		        wrdLoop(arr, index + 1, result);
		        swap(arr, index, i); // backtrack
		    }
		}

		// moves letters around 
		private void swap(char[] arr, int i, int j) {
		    char temp = arr[i];
		    arr[i] = arr[j];
		    arr[j] = temp;
		}
	
}
