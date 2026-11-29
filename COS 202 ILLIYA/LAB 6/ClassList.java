//ILLIYA YUSUF ILLIYA
//CIS/CSC/24/074
//TASK 6.6

/*
 * A simple class to represent a list of students.
 */

public class ClassList {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Ahanna",   78),
            new Student("Ken",   73),
            new Student("Gift",   80),
            new Student("Dave",   54),
            new Student("Amanda",     67),
            new Student("Fredrick",   57),
            new Student("Martha",   45),
            new Student("Henry",   34),
            new Student("Yusuf",     92),
            new Student("Adams",    75)
        };

        if (students.length == 0) {
            System.out.println("No students.");
            return;
        }

        // Highest — single pass, no Math.max needed
        Student top = students[0];
        int sum = 0;
        for (Student s : students) {
            sum += s.getScore();
            if (s.getScore() > top.getScore()) {
                top = s;
            }
        }

        double average = (double) sum / students.length;

        System.out.println("Top student: " + top);
        System.out.println("Average:     " + String.format("%.2f", average));
    }
}