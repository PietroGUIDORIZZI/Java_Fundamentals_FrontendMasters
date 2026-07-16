package sorts;

public class InsertionSortStringArr {
    public static void insertionSortS(String[] arr) {
        for (int i = 1; i < arr.length; i++) {
            String temp = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].compareToIgnoreCase(temp) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j+1] = temp;
        }
    }

    public static void main(String[] args) {
        String[] names = {"Duda", "Bruna", "Carola", "Ana"};
        for (String s : names) {
            System.out.print(s + " | ");
        }
        System.out.println();
        insertionSortS(names);
        for (String s : names) {
            System.out.print(s + " | ");
        }
    }
}
