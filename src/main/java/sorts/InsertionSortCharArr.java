package sorts;

public class InsertionSortCharArr {
    public static void main(String[] args) {
        char[] c = {'p', 'i', 'e', 't', 'r', 'o'};
        for (char ca : c) {
            System.out.print(ca + " ");
        }
        insertSort(c);
        System.out.println();
        for (char ca : c) {
            System.out.print(ca + " ");
        }
    }

    private static void insertSort(char[] c) {
        for (int i = 1; i < c.length; i++) {
            char temp = c[i];
            int left = i - 1;
            while (left >= 0 && c[left] > temp ){
                c[left + 1] = c[left];
                left--;
            }
            c[left + 1] = temp;
        }
    }
}
