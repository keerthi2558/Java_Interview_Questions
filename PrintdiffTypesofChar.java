package JavaPractice;

public class PrintdiffTypesofChar {
//	13. Write a program to count the characters, digits
//	and Special Characters from the given String?
//	Ex: Nacre@123%
//	Output: Characters are 5
//	Special Characters are 2
//	Digits are 3

	public static void main(String[] args) {
		String s = "keerthi@123#";
		
		int lettercount = 0, digitcount = 0, splcount = 0;
		
		for(int i=0; i<s.length(); i++) {
			char c = s.charAt(i);
			if(Character.isLetter(c)) {
				lettercount++;
			}
			else if(Character.isDigit(c)) {
				digitcount++;
			}
			else {
				splcount++;
			}
		}
		System.out.println("Character are "+ lettercount );
		System.out.println("Digits are "+  digitcount );
		System.out.println("Special Character are "+ splcount );

	}

}
