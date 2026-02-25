package StringLearning;

public class Anagrams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1 = "cat";
		String s2 = "act";

		boolean isAnagram = true;

		if (s1.length() != s2.length()) {
			isAnagram = false;

		} else {

			char[] a = s1.toCharArray();
			char[] b = s2.toCharArray();

			for (int i = 0; i < a.length; i++) {

				boolean found = false;

				for (int j = 0; j < b.length; j++) {

					if (a[i] == b[j]) {
						b[j] = '0';
						found = true;
						break;
						
						//Now next time, that position cannot match again It acts like:“This character is already consumed.”
					}
				}

				if (!found) {
					isAnagram = false;
					break;

				}
			}
		}

		if (isAnagram) {
			System.out.println("Anagram");
		} else {
			System.out.println("Not Anagram");
		}

	}

}

/*
 * “If I find the same character in second string,
mark it as used,
remember that I found it,
and stop searching.”
*/
