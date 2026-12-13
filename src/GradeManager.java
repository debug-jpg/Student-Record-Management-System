/**
 * This code will be explained by Renz Christian Brobio"
 *
 * @author Renz Christian Brobio
 */
import java.util.LinkedList;
import java.util.Scanner;

public class GradeManager {
    private final String[] subjects = {
        "Math",
        "English",
        "Science",
        "IT",
        "History"
    };
    private final Scanner userInput = new Scanner(System.in);

    public void GradingSystem(LinkedList<Student> students) {
        for (Student s : students) {
            System.out.println("Grades for " + s.getName());

            for (int i = 0; i < subjects.length; i++) {
                System.out.print(" " + subjects[i] + ": ");
                s.setGrade(i, userInput.nextDouble());
            }

            System.out.println("Average: " + s.getAverage());

            System.out.println();
        }
    }

    public void encodeGrades(Student stud) {
        for (int i = 0; i < subjects.length; i++) {
            System.out.print(subjects[i] +  ": ");
            stud.setGrade(i, userInput.nextDouble());
        }

        System.out.println("Average: " + stud.getAverage());
    }

    public String[] getSubjects() {
        return subjects;
    }
}
