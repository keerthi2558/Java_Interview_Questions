package JavaPractice;

public class PrintDuplicateChar {
//	Write a program to print duplicate characters
//	from the given String?
//	Ex: Programming

	public static void main(String[] args) {
		String s = "programming";
		
		for(int i =0; i<s.length(); i++) {
			char ch = s.charAt(i);
			if(s.indexOf(ch)<i) {
				continue;
			}
			int count = 0;
			for(int j =0;  j<s.length(); j++) {
				if(s.charAt(j)==ch) {
					count++;
				}
			}
			if(count>1) {
				System.out.println(ch + "="+ count );
			}
		}

	}

}
