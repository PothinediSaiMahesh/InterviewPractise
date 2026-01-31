package in.com.example;

public class SortanArrayWithoutbuilt {

	public static void main(String[] args) {
		int[] arr = {5,2,3,1,4,6,7,8,9};
		
		for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
		
		System.out.print("Sorted Array: ");
        for (int n : arr) System.out.print(n + " ");
    }
}