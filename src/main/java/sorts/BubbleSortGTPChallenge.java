package sorts;

public class BubbleSortGTPChallenge {
    public static void bbSort(String[]arr){
        int l = arr.length;

        for (int pass = 0; pass < l - 1; pass++) {
            boolean swapped = false;
            for (int i = 0; i < l -1 -pass; i++) {
                if(arr[i].compareTo(arr[i+1]) > 0 ){
                    String temp = arr[i];
                    arr[i] = arr[i+1];
                    arr[i+1]= temp;
                    swapped=true;
                }
            }
            if (!swapped){
                break;
            }

        }
    }
    public static void main(String[] args) {
        String[] names = {"Pietro", "Ana", "Carlos", "Bruno"};
        for(String n : names){
            System.out.print(n + " | ");
        }
        System.out.println();
        bbSort(names);
        for (String n : names){
            System.out.print(n + " | ");
        }
    }
}
