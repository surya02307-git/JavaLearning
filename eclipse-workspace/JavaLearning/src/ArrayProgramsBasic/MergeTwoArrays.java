package ArrayProgramsBasic;

public class MergeTwoArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = { 1, 2, 3 };
		int[] b = { 4, 5, 6 };

		int[] merged = new int[a.length + b.length];

		int index = 0;

		for (int merge : a) {

			merged[index++] = merge;
		}

		for (int merge : b) {

			merged[index++] = merge;
		}

		for (int merge : merged) {
			System.out.print(merge + " ");
		}

	}

}
