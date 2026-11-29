//ILLIYA YUSUF ILLIYA
//CIS/CSC/24/074
//TASK 6.2

/*
 * A simple class to represent a student.
 */

public class StudentTest {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Amanda", 45),
            new Student("Omeye", 66),
            new Student("Ken", 67),
            new Student("Denmark", 47),
            new Student("Yusuf",   56)
        };

        for (Student s : students) {
            System.out.println(s);   // calls toString() implicitly
        }
    }
}