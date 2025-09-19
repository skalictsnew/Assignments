import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import java.util.ArrayList;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        StudentService service = (StudentService) context.getBean("studentService");

        List<Student> students = new ArrayList<>();
        students.add(new Student(3, "Alice", 85));
        students.add(new Student(1, "Bob", 92));
        students.add(new Student(2, "Charlie", 85));
        students.add(new Student(4, "David", 75));

        service.printStudentRankings(students);
    }
}
