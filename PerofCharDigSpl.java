package JavaPractice;

public class PerofCharDigSpl {
//	16. Write a program to find the percentages of
//	characters, Digits and Special characters from the
//	given String?
	public static void main(String[] args) {
		String s = "keerthi@12354#*^";
		int charcount =0, digcount =0, splcount =0;
		int total = s.length();
		for(int i=0; i<s.length(); i++) {
			char c = s.charAt(i);
			if(Character.isLetter(c)) {
				charcount++;
			}
			else if(Character.isDigit(c)) {
				digcount++;
			}
			else {
				splcount++;
			}
			
		}
		double charper = charcount*100/total;
		double digitper = digcount*100/total;
		double splper = splcount*100/total;
		System.out.println("Characters are "+ charper+"percent");
		System.out.println("Digits are "+ digitper+"percent");
		System.out.println("SpecialCharacters are "+ splper+"percent");

	}

}
