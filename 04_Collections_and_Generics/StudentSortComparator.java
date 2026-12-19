import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Student {
    String name;
    int score;

    Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public String toString() {
        return name + " (" + score + ")";
    }
}

public class StudentSortComparator {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Aman", 82));
        students.add(new Student("Priya", 95));
        students.add(new Student("Karan", 82));

        students.sort(
            Comparator.comparingInt((Student s) -> s.score)
                .reversed()
                .thenComparing(s -> s.name)
        );

        System.out.println("Sorted leaderboard: " + students);
    }
}
