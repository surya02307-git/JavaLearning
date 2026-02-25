package Java_RahulShetty;

public class MutliDimentional_Max_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[][] abc = { { 2, 4, 5 }, { 7, 6, 5 }, { 11, 3, 1 } };

		int max = abc[0][0];

		for (int i = 0; i < 3; i++) {

			for (int j = 0; j < 3; j++) {

				if (abc[i][j] > max) {
					max = abc[i][j];

				}
			}

		}
		System.out.println(max);

	}

}
