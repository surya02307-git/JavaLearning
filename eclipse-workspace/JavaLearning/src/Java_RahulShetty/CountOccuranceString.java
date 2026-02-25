package Java_RahulShetty;

public class CountOccuranceString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int count = countOccurancesOfString("suryyya", 'y');
		System.out.println(count);

	}

	public static int countOccurancesOfString(String word, char c) {

		int count = 0;
		
		for (int i = 0; i < word.length(); i++) {

			if (word.charAt(i) == c) {
				count++;
			}
		}

		return count;
	}

}
