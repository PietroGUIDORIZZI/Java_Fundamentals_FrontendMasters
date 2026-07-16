package sorts;

public class SelectionSortStringArr {
    public static void main(String[] args) {
        String[] names = {"Bruna", "Pietro", "Camila", "Leandro", "Amanda"};
        for (String n : names) {
            System.out.printf("%s |", n);
        }
        System.out.println();
        selectionSort2(names);
        for (String n : names) {
            System.out.printf("%s |", n);
        }
    }

    private static void selectionSort2(String[] names) {
        for (int i = 0; i < names.length - 1; i++) {
            int s = i;
            for (int j = i + 1; j < names.length; j++) {
                if (names[j].compareToIgnoreCase(names[s]) < 0) {
                    s = j;
                }

            }
            if (s != i) {
                String temp = names[i];
                names[i] = names[s];
                names[s] = temp;
            }
        }
    }
}
