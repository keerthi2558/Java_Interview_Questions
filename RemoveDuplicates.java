package JavaPractice;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class RemoveDuplicates {

	public static void main(String[] args) {
		String s = "apple";
		
		String result = removeDuplicates(s);
		
		System.out.println("original string : " + s);
		System.out.println("String After remove duplicates : " + result);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);
        list.add(20);

        System.out.println("Original List: " + list);

        // Convert to HashSet to remove duplicates
        HashSet<Integer> set = new HashSet<>(list);

        // Convert back to ArrayList
        ArrayList<Integer> uniqueList = new ArrayList<>(set);

        System.out.println("List after removing duplicates: " + uniqueList);
    }
	
	public static String removeDuplicates(String s) {
		
		LinkedHashSet<Character> set = new LinkedHashSet<>();
		
		for(char c: s.toCharArray()) {
			set.add(c); // store unique char
		}
		
		 StringBuilder sb = new StringBuilder();
		 
		 for(char c1: set) {
			 sb.append(c1);
		 }
		return sb.toString();
		
	}

}
