package JavaPractice;

public class CapandSmall {
//	14. Write a program to count the Capital letters
//	and Small letters from the given String?
//	Ex: Nacre Software
//	Output: Capital Characters are 2
//	Small Characters are 11
	public static void main(String[] args) {
		String s = "NacreSoftware";
		int smallletters = 0, capitalletters = 0;
		for(int i = 0; i<s.length(); i++) {
			char c = s.charAt(i);
			if(Character.isLowerCase(c)) {
				smallletters++;
			}
			else {
				capitalletters++;
			}
		}
		System.out.println("Small Characters are" + smallletters);
		System.out.println("Capital Characters are" + capitalletters);

	}

}
