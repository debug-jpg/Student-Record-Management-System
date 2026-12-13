import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    void main() {
        Scanner userInput = new Scanner(System.in);
        StudentManager studentManager = new StudentManager("student.txt");
        GradeManager gradeManager = new GradeManager();
        LinkedList<Student> students = studentManager.readFile(gradeManager.getSubjects().length);
        RequestProcessor requestProcessor = new RequestProcessor();

        int choice;

        do {
            printMenu();
            System.out.print("Enter choice: ");
            choice = userInput.nextInt();

            switch (choice) {
                case 1: studentManager.displayStudentRecord(students, gradeManager.getSubjects()); break;
                case 2: gradeManager.GradingSystem(students); break;
                case 3: for (Student stud : students) requestProcessor.addRequest(stud); break;
                case 4: requestProcessor.processNext(); break;
                case 5: requestProcessor.displayQueue(); break;
                case 6: studentManager.displayStudentGrade(students, gradeManager.getSubjects()); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.err.println("Invalid Choice!");
            }
        } while (choice != 0);

        userInput.close();
    }

    void printMenu() {
        System.out.println("\n===== MAIN MENU =====");
        System.out.println("1. Display student records");
        System.out.println("2. Add grade");
        System.out.println("3. Add grade encoding request");
        System.out.println("4. Process next request");
        System.out.println("5. View queue");
        System.out.println("6. Display student grade records");
        System.out.println("0. Exit");
    }
}
