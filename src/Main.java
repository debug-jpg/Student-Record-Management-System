import java.util.LinkedList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentList.load();
        int choice;

        do {
            System.out.println("\nSTUDENT RECORD MANAGEMENT SYSTEM");
            System.out.println("1. View All Students");
            System.out.println("2. Input Grades");
            System.out.println("3. Sort by Average (Ranking)");
            System.out.println("4. Display Top N Students");
            System.out.println("5. Sort by Name");
            System.out.println("6. Undo Last Grade Input");
            System.out.println("0. Exit");
            choice = readNumber(input, "Enter choice: ");

            if (choice == 1) {
                StudentList.viewAll();
            } else if (choice == 2) {
                inputGrades(input);
            } else if (choice == 3) {
                StudentList.showTop(StudentList.students.size());
            } else if (choice == 4) {
                StudentList.showTop(readNumber(input, "How many top students? "));
            } else if (choice == 5) {
                StudentList.showByName();
            } else if (choice == 6) {
                UndoStack.undo();
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        System.out.println("Goodbye!");
    }

    static void inputGrades(Scanner input) {
        Student s = StudentList.find(readNumber(input, "Enter student ID: "));
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Input grades for " + s.name);
        LinkedList<Double> newGrades = new LinkedList<>();
        newGrades.add(readGrade(input, "Math: "));
        newGrades.add(readGrade(input, "English: "));
        newGrades.add(readGrade(input, "Science: "));
        newGrades.add(readGrade(input, "IT: "));
        newGrades.add(readGrade(input, "History: "));

        UndoStack.save(s);
        s.grades = newGrades;
        System.out.println("Saved. Average: " + s.getAverage());
    }

    static int readNumber(Scanner input, String message) {
        System.out.print(message);
        while (!input.hasNextInt()) {
            input.next();
            System.out.print("Numbers only. " + message);
        }
        return input.nextInt();
    }

    static double readGrade(Scanner input, String message) {
        double grade = -1;
        while (grade < 0 || grade > 100) {
            System.out.print(message);
            if (input.hasNextDouble()) {
                grade = input.nextDouble();
            } else {
                input.next();
            }
        }
        return grade;
    }
}
