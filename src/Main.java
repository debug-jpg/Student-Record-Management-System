import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    void main() {
        Scanner userInput = new Scanner(System.in);
        StudentManager studentManager = new StudentManager("student.txt");
        GradeManager gradeManager = new GradeManager();
        LinkedList<Student> students = studentManager.readFile(gradeManager.getSubjects().length);
        RequestProcessor requestProcessor = new RequestProcessor();
        Search search = new Search();
        Ranking ranking = new Ranking();

        int choice;

        do {
            printMenu();
            System.out.print("Enter choice: ");
            choice = userInput.nextInt();

            switch (choice) {
                case 1: studentManager.displayStudentRecord(students, gradeManager.getSubjects()); break;
                case 2: gradeManager.encodeGrades(students); break;
                case 3: for (Student stud : students) requestProcessor.addRequest(stud); break;
                case 4: requestProcessor.processNext(); break;
                case 5: requestProcessor.displayQueue(); break;
                case 6: studentManager.displayStudentGrade(students, gradeManager.getSubjects()); break;
                case 7: searchStudent(userInput, search, students, true); break;
                case 8: searchStudent(userInput, search, students, false); break;
                case 9:
                    ranking.displayRanking(ranking.sortByAverage(students), "Ranking by Average");
                    break;
                case 10:
                    ranking.displayRanking(ranking.sortByName(students), "Students by Name");
                    break;
                case 11:
                    System.out.print("Enter N: ");
                    ranking.displayTopN(students, userInput.nextInt());
                    break;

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
        System.out.println("7. Search by ID");
        System.out.println("8. Search by Name");
        System.out.println("9. Sort by average");
        System.out.println("10. Sort by name");
        System.out.println("11. Display top N students");
        System.out.println("0. Exit");
    }

    void searchStudent(Scanner in, Search search, LinkedList<Student> students, boolean byId) {
        System.out.print("Algorithm (1 = Linear, 2 = Binary): ");
        int algo = in.nextInt();
        in.nextLine();                      // eat the leftover newline!

        System.out.print(byId ? "Enter ID: " : "Enter name: ");
        String key = in.nextLine().trim();

        Student result;
        if (byId) {
            result = (algo == 1) ? search.linearSearchById(students, key)
                : search.binarySearchById(students, key);
        } else {
            result = (algo == 1) ? search.linearSearchByName(students, key)
                : search.binarySearchByName(students, key);
        }
        search.displayResult(result);
    }
}
