package Java_RahulShetty;

public class Multiplication {

	// Print 5 multiplication table without using multiply operator
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int result = multiply(5, 10);
		System.out.println(result);

	}

	public static int multiply(int i, int j) {
		// i has to sum itself j times to get result - Algorithm

		int k = 1;
		int sum = 0;
		while (k <= j) {

			sum = sum + i;
			k++;
		}
		return sum;
	}

}
