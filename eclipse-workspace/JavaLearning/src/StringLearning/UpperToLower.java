package StringLearning;

public class UpperToLower {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "SurYAkUmAr";

		char[] ch = str.toCharArray();

		for (int i = 0; i < ch.length; i++) {

			if (ch[i] >= 'A' && ch[i] <= 'Z') {

				ch[i] = (char) (ch[i] + 32);
			} 
			else if (ch[i] >= 'a' && ch[i] <= 'z') {
				
				ch[i] = (char) (ch[i] - 32);
			}
		}
		System.out.println(new String(ch));

	}

}
