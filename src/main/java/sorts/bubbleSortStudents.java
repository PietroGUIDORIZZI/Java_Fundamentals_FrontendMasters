package sorts;

public class bubbleSortStudents {
    public static void bubbleSortStudents(Student[] students) {
        int len = students.length;
        for (int pass = 0; pass < len - 1; pass++) {
            boolean swapped = false;
            for (int i = 0; i < len - 1 - pass; i++) {
                if(students[i].grade > students[i+1].grade ){
                    Student temp = students[i];
                    students[i]=students[i+1];
                    students[i+1]=temp;
                    swapped = true;
                }
            }
            if(!swapped);

        }

    }

    public static void main(String[] args) {
        Student student1 = new Student("Pietro", 'A');
        Student student2 = new Student("Ana", 'E');
        Student student3 = new Student("Bruno", 'C');

        Student[] students = {student1, student2, student3};
        for (Student s : students){
            System.out.println(s.name + s.grade);
        }
        bubbleSortStudents(students);
        for (Student s : students){
            System.out.println(s.name + s.grade);
        }
    }
}
