package cs341hmwk2;

public class Password {

	private String codeword;
	
	public Password(String codeword) {
		this.codeword=codeword;
	}
	
	public String getPass() {
		return codeword;
	}
	public void setPass(String codeword) {
		this.codeword=codeword;
	}
	
	//b a a a n a n a  
	public String blockCheck() {
		String result=""; //result displays the result of the block check (good or bad password)
		int warning=0;  //this will be used in the loop. if the warning is greater than 2 the password is bad
		int finalwarning =0; //this shows how big the largest block should be 
		int failure=0;
		
		//this checks that our password follows the letter block rule
		for (int i=1; i<codeword.length();i++) {
			
			if (codeword.charAt(i)==codeword.charAt(i-1)) {
				warning++; finalwarning++;
			}
			else {warning=0;}
			if (warning>1) {failure++;}
		}
		
		//if password doesn't follow length requirements (between 8-12) it fails out the gate
		
		if (codeword.length()>12 || codeword.length()<8) {return "This password fails to meet the length requirement (it must be"
				+ "at least 8 and at most 12 characters)";}
		
		else {
		if (failure>0) {
			result += " Try a better password. Letter block too large (make a password with at most 2 repeating letters) "
					+ "\n If you want a better password try reducing the letter block by: "+failure;
		}
		else {finalwarning++;
		if (finalwarning>1) {
			result +=" This is a good password! It's largest block is only:"+finalwarning+" back-to-back characters.";}
		else {result +=" This is a good password! There's not even any back-to-back characters!";}//alt ending where block size is always 1
		}
		
		return result;}
	}
}
