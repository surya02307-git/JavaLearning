package StringLearning;

public class VowelCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "surya";

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);

			if ("aeiouAEIOU".indexOf(ch) != -1) {
				System.out.println(ch + " is a Vowel");
			} 
			else {
				System.out.println(ch + " is not a Vowel");
			}
		}

	}

}
