package sorts;

public class SelectionSortObj {
    public static void main(String[] args) {
        Student student1 = new Student("Pietro",'B');
        Student student2 = new Student("Pietro",'Z');
        Student student3 = new Student("Pietro",'H');
        Student student4 = new Student("Pietro",'T');
        Student student5 = new Student("Pietro",'A');

        Student[] students = {student1,student2,student3,student4, student5};
        for (Student s : students){
            System.out.printf("%c |", s.grade);
        }
        System.out.println();
        selectionSortOb(students);
        for (Student s : students){
            System.out.printf("%c |", s.grade);
        }
    }

    private static void selectionSortOb(Student[] students) {
        for (int i = 0; i < students.length-1; i++) {
            int minIdx = i;
            for (int j = i +1; j < students.length ; j++) {
                if(students[j].grade < students[minIdx].grade){
                    minIdx = j;
                }

            }
            if( minIdx != i){
                Student temp = students[minIdx];
                students[minIdx] = students[i];
                students[i]= temp;
            }
        }
    }
}
