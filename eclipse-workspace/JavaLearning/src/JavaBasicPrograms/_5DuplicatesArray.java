package JavaBasicPrograms;

public class _5DuplicatesArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// it will print only duplicate elements

		int arr[] = { 4, 4, 2, 2, 1, 3, 3, 3 };

		for (int i = 0; i < arr.length; i++) {

			boolean alreadyPrinted = false;

			for (int j = 0; j < i; j++) {
				if (arr[i] == arr[j]) {
					alreadyPrinted = true;
					break;
				}
			}
			if (alreadyPrinted) {
				continue; // if enters inside it will skip the after for loop execution
			}
			for (int k = i + 1; k < arr.length; k++) {

				if (arr[i] == arr[k]) {
					System.out.print(arr[i]+" ");
					break;
				}
			}

		}
	}

}
