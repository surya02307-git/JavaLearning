package Java_RahulShetty;

public class MaxAdjacentIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Max Diff between any adjacent index in array

		int[] arr = { 1, 4, 9, 11, 12 };// 3 5 2 1 - 5
		// int[] arr = {1,4,8,15,17}; //3,4,7,2 - 7

		int diff = 0;

		for (int i = 0; i < arr.length - 1; i++) {

			if (arr[i + 1] - arr[i] > diff) {

				diff = arr[i + 1] - arr[i];
			}

		}
		System.out.println(diff);

	}

}
