package StringLearning;

import java.util.LinkedHashSet;

public class RemoveAllDuplicates2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "Programmming";

		LinkedHashSet<Character> set = new LinkedHashSet<>();

		// Add characters to set
		for (char ch : str.toCharArray()) {

			set.add(ch);
		}

		// Convert set back to string
		StringBuilder result = new StringBuilder();
		for (char ch : set) {

			result.append(ch);

		}

		System.out.println(result);

	}

}
