package StringLearning;

public class StringReversePreservingSpaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "s u r y a";
		System.out.println(reversePreservingSpace(str));

	}

	public static String reversePreservingSpace(String str) {

		char[] chars = str.toCharArray();
		int left = 0;
		int right = str.length() - 1;

		while (left < right) {

			if (chars[left] == ' ') {	
				left++;
			} 
			else if (chars[right] == ' ') {	
				right--;
			} 
			else {
				
				char temp = chars[left];
				chars[left] = chars[right];
				chars[right] = temp;

				left++;
				right--;
			}

		}
		return new String(chars);

	}
}
