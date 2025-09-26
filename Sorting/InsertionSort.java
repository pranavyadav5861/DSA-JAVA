package Sorting;

public class InsertionSort {
    public static void insertionSort(int arr[]) {

        for (int i = 1; i < arr.length; i++) {
            int curr = arr[i];     // Store current element
            int prev = i - 1;

            // Shift larger elements to the right
            while (prev >= 0 && arr[prev] > curr) {
                arr[prev + 1] = arr[prev];
                prev--;
            }

            // Place current element at its correct position
            arr[prev + 1] = curr;
        }
    }

    public static void printArr(int arr[]) {
        int n = arr.length;
        System.out.print("[");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);
            if (i < n - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        int arr[] = {1, 5, 7, 6, 3, 2, 4};
        insertionSort(arr);
        printArr(arr);
    }
}
