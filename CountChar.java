package JavaPractice;

public class CountChar {

//	21. Write a program to count occurrence of a given character from the String?
//	Ex: Today is Monday
//	Given Character a
//	Output: given character a occurrence is 2 times
	public static void main(String[] args) {
		String s = "Today is Mondayyyyyyyy";
		int count = 0;
		char c1 = 'y';
		for(int i =0; i<s.length(); i++) {
			char c2 = s.charAt(i);
			if(c2 == c1) {
				count++;
			}
		}
		System.out.println("given character a occurrence is "+ count + " time");
	}

}
