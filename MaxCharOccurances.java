package JavaPractice;

public class MaxCharOccurances {
//	Write a program to print Highest occurred
//	character from given String?
//
//	Ex: aaaaabbcddddd

	public static void main(String[] args) {
		
		String s = "gopalaaswamy";
		int maxcount = 0;
		char maxchar = ' ';
		for(int i=0; i<s.length(); i++) {
			char ch = s.charAt(i) ;
			if(s.indexOf(ch)<i) {
				continue;
			}
			int count = 0;
			for(int j =0; j<s.length(); j++) {
				if(s.charAt(j)==ch) {
					count++;
				}
			}
			if(count>maxcount) {
				maxcount = count;
				maxchar = ch;
			}
		
		}
		System.out.println("highest occurance of char is "+ maxchar);
		System.out.println("count "+ maxcount);
		

	}

}
