package JavaPractice;

public class ReplaceChar {
//	22. Write a program to replace given character to other given Character in the string?
//			OUTPUT Enter String:
//				This is giil
//				Enter char to replace: i
//				Enter string to replace with #
//				Th#s #s g##1
	public static void main(String[] args) {
		String s = "This is giil";
		char oldchar = 'i';
		char newchar = '#';
		
		String newstr = " ";
		for(int i=0; i<s.length();i++) {
			char c = s.charAt(i);
			if(c==oldchar) {
			  newstr += newchar;  // Replace character
        } else {
            newstr  += c;       // Keep original character
        }
			
		}
		 System.out.println("Original String: " + s);
	        System.out.println("After Replacement: " + newstr);

	}

}
