package JavaPractice;

public class PerofConsandVowels {
//	17. Write a program to find the percentages of the
//	Consonants and vowels from the given String?
	public static void main(String[] args) {
		String s = "Nacrekeerthiswamy";
		int total = s.length();
		int vowelscount = 0, conscount =0;
		for(int i = 0; i<s.length(); i++) {
			char c = s.charAt(i);
			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='a') {
				vowelscount++;
				
			}
			else {
				conscount++;
				
			}
			

	}
		double vowelpercent = vowelscount*100/total;
		double conspercent = conscount*100/total;
		System.out.println("vowels percent is "+ vowelpercent);
		System.out.println("cons percent is "+ conspercent);
	}
}
