package StringLearning;

/*
Problem:
Check if quotes in a string are properly balanced.
Quotes: ' and "

Sample Inputs and Outputs. 
Input:
He said "this is 'great'"
Output: valid

Input:
"He said 'this is great"
Output: invalid

Input:
"Today's Menu"
Output: valid

Input:
'Good "Day"'
Output: valid
*/

public class SingleQuoteDoubleQuote {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//String str = "\"He said 'this is great\" ";
		String str = "\"Today's Menu\" ";
		System.out.println(str);

		int singleQuote = 0;
		int doubleQuote = 0;

		for (char ch : str.toCharArray()) {

			if (ch == '\'') {
				singleQuote++;
			}
			if (ch == '\"') {
				doubleQuote++;
			}
		}

		if (singleQuote % 2 == 0 && doubleQuote % 2 == 0) {
			System.out.println("Valid");
		} 
		else {
			System.out.println("Invalid");
		}

	}

}
