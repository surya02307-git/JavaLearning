package Java_RahulShetty;

public class SumOFArray {

	// Create a method which accepts Array and returns sum of all the elements in array
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = { 1, 2, 3, 4, 5 };

		int sum = sumArray(a);

		System.out.println(sum);

	}

	public static int sumArray(int[] a) {

		int sum = 0;

		// Extract every value of array and sum each value with other
		for (int i = 0; i < a.length; i++) {

			sum = sum + a[i]; // 10
		}

		return sum;
	}

}
