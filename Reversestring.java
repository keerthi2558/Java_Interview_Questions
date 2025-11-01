package JavaPractice;

public class Reversestring {

	public static void main(String[] args) {
		String s = "hari";
		String reverse = "";
		for(int i=0;i<s.length(); i++) {
			char c = s.charAt(i);
			reverse = c+reverse;
			
		}
		System.out.println(reverse);

	}

}
