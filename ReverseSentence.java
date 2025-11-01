package JavaPractice;

public class ReverseSentence {
//	24. Write a Program to reverse words in a given
//	String?
//	Ex: "Java is best programming language"
//	Output "language programming best is Java".
	public static void main(String[] args) {
		String s = "Java is best programming language";
		String word = ""; String result ="";
		for(int i = s.length()-1; i>=0; i--) {
			char c = s.charAt(i);
			if(c ==' ') {
				result = result+word+" ";
				word = "";
			}
			else {
				word = c+ word ;
			}
		}
		result = result+word;
		System.out.println("Reversed string = " + result);

	}

}
