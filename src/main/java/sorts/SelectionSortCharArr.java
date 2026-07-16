package sorts;

public class SelectionSortCharArr {
    public static void main(String[] args) {
        char[] ca = {'p','i','e','t','r','o'};
        for (char c :ca){
            System.out.print(" " + c);
        }
        selectionSortChar(ca);
        System.out.println();
        for (char c :ca){
            System.out.print(" " + c);
        }
    }

    private static void selectionSortChar(char[] ca) {
        for (int i = 0; i < ca.length; i++) {
            int s = i;
            for (int j = i+1 ; j < ca.length; j++) {
                if (ca[j] < ca[s]){
                    s = j;
                }
            }
            char temp = ca[s];
            ca[s] = ca[i];
            ca[i] = temp;


        }
    }
}
