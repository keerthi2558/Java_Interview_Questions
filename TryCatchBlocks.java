package JavaPractice;

public class TryCatchBlocks {
//Is it possible to have multiple catch blocks in a single try-catch structure? Explain with an example
	  public static void main(String[] args) {
	        try {
	            int[] arr = {10, 20, 30};
	            
	            // This may cause ArithmeticException
	            int result = arr[1] / 0;  

	            // This may cause ArrayIndexOutOfBoundsException
	            System.out.println(arr[5]);  

	        } 
	        catch (ArithmeticException e) {
	            System.out.println("Arithmetic Exception: Division by zero is not allowed.");
	        } 
	        catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Array Index Out Of Bounds Exception: Invalid array index accessed.");
	        } 
	        catch (Exception e) {
	            System.out.println("General Exception: " + e.getMessage());
	        }

	        System.out.println("Program continues after handling exception.");
	    }
}
