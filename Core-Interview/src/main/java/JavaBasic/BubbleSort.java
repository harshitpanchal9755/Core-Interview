package JavaBasic;

public class BubbleSort {

	public static void main(String[] args) {

		int[] arr = { 5,9,2, 7, 6, 8, 3 };

		int temp = 0;

		for (int i = 0; i < arr.length; i++) {

			for (int j = i; j < arr.length; j++) {

				if (arr[i] > arr[j]) {

					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}

			System.out.println(arr[i]);

		}
	}

}
