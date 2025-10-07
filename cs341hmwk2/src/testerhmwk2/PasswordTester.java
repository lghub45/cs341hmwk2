package testerhmwk2;
import cs341hmwk2.Password;

public class PasswordTester {

	public static void main(String[] args) {
		Password test = new Password("12345678");
		System.out.println(test.blockCheck());
		Password test2 = new Password("12345677");
		System.out.println(test2.blockCheck());
		Password test3 = new Password("12345666");
		System.out.println(test3.blockCheck());
		Password test4 = new Password("1234567890123");
		System.out.println(test4.blockCheck());
		Password test5 = new Password("123");
		System.out.println(test5.blockCheck());
	}
	
}
