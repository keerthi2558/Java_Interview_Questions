package JavaPractice;
import java.util.LinkedHashSet;

public class RemoveDuplicateCharacters {
    public static void main(String[] args) {
        String input = "banana";

        // Using LinkedHashSet to maintain insertion order
        LinkedHashSet<Character> set = new LinkedHashSet<>();

        for (char c : input.toCharArray()) {
            set.add(c);
        }

        // Build the result string
        StringBuilder result = new StringBuilder();
        for (char c : set) {
            result.append(c);
        }

        System.out.println("Original String: " + input);
        System.out.println("After removing duplicates: " + result.toString());
    }
}
