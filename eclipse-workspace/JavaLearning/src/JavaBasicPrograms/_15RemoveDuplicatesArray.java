package JavaBasicPrograms;

public class _15RemoveDuplicatesArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 1, 2, 3, 3, 4, 5, 5, 5, 7, 7 };

		int temp[] = new int[arr.length];

		int j = 0;

		for (int i = 0; i < arr.length; i++) {

			boolean isDuplicate = false;

			for (int k = 0; k < j; k++) {
				if (arr[i] == temp[k]) {
					isDuplicate = true;
					break;
				}
			}
			if (!isDuplicate) {
				temp[j] = arr[i];
				j++;
			}
		}
		for (int i = 0; i < j; i++) {
			System.out.print(temp[i]+" ");
		}

	}

	

}
