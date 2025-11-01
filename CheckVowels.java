package JavaPractice;

public class CheckVowels {
//	12. Write a program to whether check given string
//	contains vowels or not?
//	Ex: nacre123
//	Output: Given String Contains vowels
	public static void main(String[] args) {
		String s = "keerthi@123";
		boolean hasVowel = false;
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
				hasVowel = true;
				break;
			}

		}
		if(hasVowel) {
			System.out.println("Given String Contains vowels");
			
		}
		else {
			System.out.println("Given String not Contains vowels");

		}

	}

}
