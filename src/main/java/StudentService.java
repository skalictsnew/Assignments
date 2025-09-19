import java.util.Collections;
import java.util.List;

public class StudentService {
    public void printStudentRankings(List<Student> students) {
        Collections.sort(students, new StudentRankComparator());
        System.out.println("Student Rankings:");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
