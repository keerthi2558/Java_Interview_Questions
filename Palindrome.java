package JavaPractice;

public class Palindrome {

	public static void main(String[] args) {
		String s = "madam";
		
		for(int i=0; i<s.length()/2;i++) {
			char c = s.charAt(i);
			char c2 = s.charAt(s.length()-i-1);
			if(c==c2) {
				
			}
			else{
				System.out.println(s+"is not a palindrome");
			}
			
			
		}
		System.out.println(s + " is a palindrome");
		
		
	}

}
