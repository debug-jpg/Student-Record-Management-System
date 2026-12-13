import java.io.*;
import java.util.LinkedList;

public class Main {
    void main() throws IOException {
        StudentManager studentManager = new StudentManager("student.txt");
        GradeManager gradeManager = new GradeManager();

        LinkedList<Student> students = studentManager.readFile(gradeManager.getSubjects().length);
        studentManager.displayStudentRecord(students, gradeManager.getSubjects());
        gradeManager.GradingSystem(students);

//        gradeManager.GradingSystem(studentManager.readFile(gradeManager.subjects.length));
    }
}
