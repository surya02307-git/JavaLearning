package JavaBasicPrograms;

public class _14FirstNonRepeatingCharacterString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "suryas";

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);

			boolean repeat = false;

			for (int j = i + 1; j < str.length(); j++) {

				if (ch == str.charAt(j)) {
					repeat = true;
					System.out.println("Repeated Character: " + ch);
					break;
				}
			}
			if (repeat == false) {
				System.out.println("Non repeated character: " + ch);
				break;
			}
		}

	}

}
