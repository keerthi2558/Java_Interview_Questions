package JavaPractice;

import java.util.Arrays;

public class Anagram {
//	20. Write a program to Check whether two given
//	Strings are anagram or not?
//	Ex: Str1= reaction Str2: creation
//	Output: Two Strings are anagrams
	public static void main(String[] args) {
		String s1 = "reaction";
		String s2 = "creation";
		
		if(s1.length()!=s2.length()) {
			System.out.println("Given string lengths are not equal so its not a Anagram");
			return;
		}
		char [] a1 = s1.toCharArray();
		char [] a2 = s2.toCharArray();
		Arrays.sort(a1);
		Arrays.sort(a2);
		if(Arrays.equals(a1, a2)) {
			System.out.println("Given string are anagram");
		}
		else {
			System.out.println("Given string are not anagram");
		}

	}

}
