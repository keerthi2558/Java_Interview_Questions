package JavaPractice;

public class CountOccuranceofChar {
//	Write a program to count the number of
//	occurrences of each character in a string?
//	Ex: apple
//Output: a-1 p-2 1-1 e-1

	public static void main(String[] args) {
		String s = "keerthi";
		
		for(int i = 0;i< s.length(); i++) {
			char ch = s.charAt(i);
			if(s.indexOf(ch)<i) {
				continue;
			}
			int count = 0;
			for(int j=0;j<s.length();j++ ) {
				if(s.charAt(j)==ch) {
					count++;
				}
			}
			System.out.println(ch + "-" + count);
		}

	}

}
