import java.util.Comparator;

public class StudentRankComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        if (s2.getMarks() != s1.getMarks()) {
            return Integer.compare(s2.getMarks(), s1.getMarks()); // Descending marks
        } else {
            return Integer.compare(s1.getId(), s2.getId()); // Ascending id
        }
    }
}
