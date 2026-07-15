package sorts;

public class BubbleSortString {
    public static void main(String[] args) {
        String word = "pietro";
        int l = word.length();
        char[] c = word.toCharArray();

        for (int pass = 0; pass < l -1; pass++) {
            boolean swapped = false;
            for (int i = 0; i < l - 1 - pass; i++) {
                if(c[i] > c[i+1]){
                    char temp = c[i];
                    c[i] = c[i+1];
                    c[i+1] = temp;
                    swapped = true;
                }

            }
            if (!swapped){
                break;
            }
        }

        System.out.println(new String(c));


    }
}
