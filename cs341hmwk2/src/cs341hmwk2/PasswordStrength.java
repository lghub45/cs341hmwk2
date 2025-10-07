package cs341hmwk2;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;

public class PasswordStrength {

	private JFrame frame;
	private JTextField password;
	private JButton passwordBtn = new JButton("Test Password");
	private JTextArea resultArea = new JTextArea();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PasswordStrength window = new PasswordStrength();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application using the windowbuilder.
	 * makes sure to listen for button clicks as well 
	 */
	public PasswordStrength() {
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
		
		JLabel lblNewLabel = new JLabel("Test your Password's Strength");
		lblNewLabel.setBounds(30, 10, 208, 13);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblInputAPassword = new JLabel("Input a password and we'll see if it's a good one based on the Letter Block");
		lblInputAPassword.setBounds(30, 33, 453, 13);
		frame.getContentPane().add(lblInputAPassword);
		
		JLabel lblIfTheLetter = new JLabel("If the Letter Block is larger than 2,");
		lblIfTheLetter.setBounds(30, 45, 239, 13);
		frame.getContentPane().add(lblIfTheLetter);
		
		password = new JTextField();
		password.setBounds(30, 68, 374, 35);
		frame.getContentPane().add(password);
		password.setColumns(10);
		
		//password test button
		passwordBtn.setBounds(30, 112, 144, 21);
		frame.getContentPane().add(passwordBtn);
		
		JLabel result = new JLabel("Result");
		result.setBounds(30, 138, 166, 13);
		frame.getContentPane().add(result);
		
		//where the result text will go
		resultArea.setBounds(30, 161, 602, 63);
		frame.getContentPane().add(resultArea);
		
		JLabel lblNewLabel_1 = new JLabel("the password isn't that strong so choose wisely!");
		lblNewLabel_1.setBounds(30, 56, 374, 13);
		frame.getContentPane().add(lblNewLabel_1);
	}
	
	//listens for buttons clicks
		private void btnClick(){
			passwordBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			passwordTest();
			}
			});
			}
	//tests the password provided in the textField
		private void passwordTest() {
			String codename = password.getText(); //put our entered password into a string
			Password testWord = new Password(codename); //turn this string into a Password
			resultArea.setText(testWord.blockCheck()); //the results of our blochCheck go in the resultArea
		}
}
