package JavaPractice;

public class ReverseWordInString {
//	25. Write a program to reverse Words of the Given String?
//	Ex: "Today is Monday"
//	Output: yadoT si yadnoM
	public static void main(String[] args) {
		String s = "Today is Monday";
		String word = ""; String result = "";
		for (int i = 0; i<s.length(); i++) {
			char c = s.charAt(i);
			if(c==' ') {
				result = result+word+" ";
				word = "";
				
			}
			else {
				word = c + word ;
			}
		}
		result = result+word;
		System.out.println("Reversed string = " + result);

	}

}
