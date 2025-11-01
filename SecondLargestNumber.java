package JavaPractice;

public class SecondLargestNumber {
//Find the second largest number in an array using Java.
	public static void main(String[] args) {
		int [] numbers = { 12, 3, 9, 24, 56};
		
		int firstlargest = Integer.MIN_VALUE;
		int secondlargest = Integer.MIN_VALUE;
		
		for(int num: numbers) {
			 if(num>firstlargest) {
				 secondlargest = firstlargest;
				 firstlargest = num;
			}
			 else if(num>secondlargest && num != firstlargest ) {
				 secondlargest = num;
				
			 
			 }
			 if(secondlargest==Integer.MIN_VALUE){
				 System.out.println("There is no second largest number");
				 
			 }
			 else {
				 System.out.println("second largest number"+secondlargest);
				 
			 }
		}

	}

}
