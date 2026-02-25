package JavaBasicPrograms;

public class _17ReverseSenetence_Each_Words {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "Java is a Super Language";

		String[] words = str.split(" ");

		String revSentence = "";

		for (int i = 0; i < words.length; i++) {

			String word = words[i];
			
			String revWord = "";

			for (int j = word.length() - 1; j >= 0; j--) {

				revWord = revWord + word.charAt(j);
			}
			revSentence = revSentence + revWord + " ";
		}
		System.out.print(revSentence);
	}
}
