package JavaPractice;

public class CheckSpecialChar {
//	11. Write a program to whether check given string
//	contains Special Characters or not?
//	Ex: nacre123@#
	public static void main(String[] args) {
		String s = "nacre123@#";
		
		System.out.println(s + "="+ checkSpecialChar(s));

	}
	public static boolean checkSpecialChar(String str) {
		for(int i =0; i<str.length();i++) {
			char ch = str.charAt(i);
			if(!Character.isLetterOrDigit(ch)) {
				System.out.println("string contains special char");
				return true;
			}
		}
		return false;
	}

}
