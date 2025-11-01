package JavaPractice;

public class CheckDigitsinString {
//	10. Write a program to whether check given string
//	contains digits or not?
//	Ex: nacre123; nacre#$
//	Output: Given String Contains Digits
//	String not contain Digits
	public static void main(String[] args) {
	String s1 = "nacre123";
	String s2 = "nacre#$";
	
		System.out.println(s1+ "="+ checkDigits(s1));
		System.out.println(s2+ "="+ checkDigits(s2));
	}
	public static boolean checkDigits(String s) {
		
		for(int i = 0; i<s.length(); i++) {
			if(Character.isDigit(s.charAt(i))) {
				return true;
			}
		}
		return false;
	}

}
