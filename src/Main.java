import java.io.*;
import java.util.LinkedList;

public class Main {
    void main() throws IOException {
        StudentManager studentManager = new StudentManager("student.txt");
        GradeManager gradeManager = new GradeManager();
        RequestProcessor requestProcessor = new RequestProcessor(gradeManager);

        LinkedList<Student> students = studentManager.readFile(gradeManager.getSubjects().length);

        studentManager.displayStudentRecord(students, gradeManager.getSubjects());
        System.out.println();
        gradeManager.GradingSystem(students);

        for (Student s : students) {
            requestProcessor.addRequest(s);
        }

        requestProcessor.displayQueue();
        requestProcessor.processAll();

        studentManager.displayStudentGrade(students, gradeManager.getSubjects());
    }
}
