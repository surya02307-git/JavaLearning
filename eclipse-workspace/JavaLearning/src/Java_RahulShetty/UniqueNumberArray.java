package Java_RahulShetty;

import java.util.ArrayList;

public class UniqueNumberArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 3, 2, 5, 6, 5, 2, 3, 1, 23 };

		ArrayList<Integer> al = new ArrayList<>();

		for (int i = 0; i < arr.length; i++) {

			int k = 0;

			if (!al.contains(arr[i])) {

				al.add(arr[i]);
				k++;

				for (int j = i + 1; j < arr.length; j++) {

					if (arr[i] == arr[j]) {

						k++;
					}

				}
				System.out.print(arr[i] + " - ");
				System.out.println(k);

				if (k == 1) {
					System.out.println(arr[i] + " is unique number");
				}

			}

		}

	}

}
