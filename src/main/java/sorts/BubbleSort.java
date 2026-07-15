package sorts;

import java.util.Random;

public class BubbleSort {
    public static void bubbleSort(int[] arr){
        int len = arr.length;

        for (int pass = 0; pass < len - 1; pass++) {
            boolean swapped = false;
            for (int i = 0; i < len - 1 - pass; i++) {
                if(arr[i] > arr[i+1]){
                    int temp = arr[i];
                    arr[i] = arr[i+1];
                    arr[i+1] = temp;
                    swapped = true;
                }

            }
            if(!swapped){
                break;
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = new int[6];
        Random rd = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rd.nextInt(0,10);
            System.out.printf(" %d |", arr[i]);
        }
        System.out.println();
        bubbleSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " |");
        }
    }
}
