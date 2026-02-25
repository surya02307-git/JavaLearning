package StringLearning;

public class Replace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "suryaaa";

		String output = "";

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);

			if (ch == 'a') {
				output = output + '*';
			} else {
				output = output + ch;
			}
		}
		System.out.println(output);
	}

}
