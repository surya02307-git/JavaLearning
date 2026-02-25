package JavaBasicPrograms;

public class __10StringPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "radar";

		String res = "";
		
		//String rev = new StringBuilder(str).reverse().toString();

		for (int i = str.length() - 1; i >= 0; i--) {

			res = res + str.charAt(i);

		}
		System.out.println(res);

		if (str.equals(res)) {
			System.out.println("String Palidnrom");
		} else {
			System.out.println("String not Palindrom");
		}

	}

}
