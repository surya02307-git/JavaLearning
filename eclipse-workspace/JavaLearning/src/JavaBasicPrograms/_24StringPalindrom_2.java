package JavaBasicPrograms;

public class _24StringPalindrom_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "madam";
		boolean isPalindrome = true;

		int left = 0;
		int right = str.length() - 1;

		while (left < right) {

			if (str.charAt(left) != str.charAt(right)) {
				isPalindrome = false;
				break;

			}

			left++;
			right--;
		}

		if (isPalindrome) {
			System.out.println("String is Palindrom");
		} else {
			System.out.println("String is not Palindrom");
		}

	}

}
