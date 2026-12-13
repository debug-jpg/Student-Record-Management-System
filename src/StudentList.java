import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Scanner;

public class StudentList {
    static LinkedList<Student> students = new LinkedList<>();

    public static void load() {
        try {
            Scanner file = new Scanner(new File("students.txt"));
            while (file.hasNextLine()) {
                Scanner line = new Scanner(file.nextLine());
                line.useDelimiter("\\|");
                if (line.hasNextInt()) {
                    int id = line.nextInt();
                    String name = line.next();
                    int age = line.nextInt();
                    String gender = line.next();
                    students.add(new Student(id, name, age, gender));
                }
            }
            file.close();
        } catch (FileNotFoundException e) {
            System.out.println("students.txt not found.");
        }
    }

    public static void viewAll() {
        System.out.println("\nID\tName\t\tAge\tGender");
        for (Student s : students) {
            s.showDetails();
        }
    }

    public static Student find(int id) {
        for (Student s : students) {
            if (s.id == id) {
                return s;
            }
        }
        return null;
    }

    public static void swap(int j) {
        Student temp = students.remove(j);
        students.add(j + 1, temp);
    }

    public static void sortByAverage() {
        for (int i = 0; i < students.size() - 1; i++) {
            for (int j = 0; j < students.size() - 1 - i; j++) {
                if (students.get(j).getAverage() < students.get(j + 1).getAverage()) {
                    swap(j);
                }
            }
        }
    }

    public static void sortByName() {
        for (int i = 0; i < students.size() - 1; i++) {
            for (int j = 0; j < students.size() - 1 - i; j++) {
                if (students.get(j).name.compareToIgnoreCase(students.get(j + 1).name) > 0) {
                    swap(j);
                }
            }
        }
    }

    public static void showTop(int n) {
        sortByAverage();
        if (students.isEmpty() || students.get(0).grades.isEmpty()) {
            System.out.println("No grades yet. Please input grades first.");
            return;
        }

        System.out.println("\nRank\tID\tName\t\tAverage");
        for (int i = 0; i < n && i < students.size(); i++) {
            if (!students.get(i).grades.isEmpty()) {
                System.out.print((i + 1) + "\t");
                students.get(i).showResult();
            }
        }
    }

    public static void showByName() {
        sortByName();
        System.out.println("\nID\tName\t\tAverage");
        for (Student s : students) {
            s.showResult();
        }
    }
}
