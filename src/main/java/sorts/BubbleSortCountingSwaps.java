package sorts;

import java.util.Random;

public class BubbleSortCountingSwaps {
    public static void bubbleSortCountingSwaps(int[] arr) {
        int swapCount = 0;
        int l = arr.length;
        for (int pass = 0; pass < l - 1; pass++) {
            boolean swapped = false;
            for (int i = 0; i < l - 1 - pass; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                    swapCount++;
                }

            }
            if (!swapped) {
                System.out.println(swapCount);
                break;
            }

        }
    }

    public static void main(String[] args) {
        int[] arr = {7, 2, 9, 1, 5};


        System.out.println();
        bubbleSortCountingSwaps(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " |");
        }
    }
}