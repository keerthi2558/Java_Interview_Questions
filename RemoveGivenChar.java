package JavaPractice;

public class RemoveGivenChar {
//	Write a program to remove the given Character
//	from the given String?
//	Ex: nacre Software
//	Remove character: a
//	Output: ncre Softwre
	public static void main(String[] args) {
		String s = "ncre Softwre";
		char removable = 'a';
		String result = " ";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch != removable) {
				result = result + ch;
			}

		}
		System.out.println(result);

	}

}
