package JavaPractice;

public class CountConsandVowels {
//	15. Write a program to count the consonants and
//	vowels from the given String?
//	Ex: Nacre
//	Output: Vowels are 2
//	Consonants are 3

	public static void main(String[] args) {
		String s = "Nacre";
		String vowels = " ";
		String cons = " ";
		int vowelscount = 0, conscount =0;
		for(int i = 0; i<s.length(); i++) {
			char c = s.charAt(i);
			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='a') {
				vowelscount++;
				vowels = vowels+c;
			}
			else {
				conscount++;
				cons =cons+c;
			}
			
		}
		System.out.println("Vowels are: " + vowels + " and count of vowels is "+ vowelscount);
		System.out.println("Consonants are: "+cons +" and count of cons is " + conscount);

	}

}
