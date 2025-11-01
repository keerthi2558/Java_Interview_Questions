package JavaPractice;

public class RoughClass {

	public static void main(String[] args) {
		//sum of even numbers 
		int i ;
		int sum = 0;
		for(i=0; i<=10;i++) {
			if(i%2==0) {
				sum = sum+i;
			}
			
		}
		System.out.println(sum);
		
		//sum of squares
		int j;
		
		for(j=0; j<=6;j++) {
			sum = sum+(j*j);
			
		}
		System.out.println(sum);
		
		//Reverse of a string 
		String s = "keerthi";
		String reverse = "";
		for(int k=0;k<s.length();k++) {
			char c = s.charAt(k);
			reverse = c+reverse;
		}
		System.out.println(reverse);
		
		//find vowels in a string 
		String s1 = "keerthi";
		int count = 0;
		for(int a= 0; a<s1.length();a++) {
			char c1 = s1.charAt(a);
			if(c1=='a'||c1=='e'||c1=='i'||c1=='o'||c1=='u') {
				count++;
				
			}
		}
		System.out.println("vowels count in keerthi: " + count);

		// Find a string Polindrome
		String s2 = "madam";
		for(int b=0; b<s2.length()/2; b++) {
			char c2 = s2.charAt(b);
			char c3 = s2.charAt(s2.length()-b-1);
			if(c2==c3) {
				
			}
			else {
				System.out.println(s2+ "is not a Polindrome ");
			}
		
			
		}
		System.out.println(s2+ "is a Polindrome ");

	}

}
