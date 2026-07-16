package sorts;

public class SelectionSort {
    public static void main(String[] args) {
        int arr[] = {5, 1, 4, 3, 6};
        for (int a : arr) {
            System.out.printf(" " + a);
        }
        selectionSort(arr);
        System.out.println();
        for (int a : arr) {
            System.out.printf(" " + a);
        }
    }

    private static void selectionSort(int[] arr) {
        //comparar
        for (int i = 0; i < arr.length; i++) {
            int s = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[s]) {
                    s = j;

                }
            }
            int temp = arr[i];
            arr[i] = arr[s];
            arr[s] = temp;
        }
    }
}
