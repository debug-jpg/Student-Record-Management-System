/**
* This code will be explained by Jhon Michael Capiz"
*
* @author Jhon Michael Capiz
*/
import java.io.*;
import java.util.LinkedList;

public class StudentManager {
    String file;

    // Initializes the file.
    public StudentManager(String file) {
        this.file = file;
    }

    /**
     * ONLY display the student records, grades are not included.
     *
     * @param students
     * @param subjects
     */
    public void displayStudentRecord(LinkedList<Student> students, String[] subjects) {
        System.out.println("=".repeat(50));
        System.out.printf("%32s%n", "Student Record");
        System.out.println("=".repeat(50));
        System.out.println();
        System.out.printf("%-8s%-30s%-8s%s%n", "ID", "Name", "Age", "Sex");
        System.out.println("-".repeat(50));

        for (Student studs : students) {
            System.out.printf("%-8s%-30s%-8s%s%n",
                              studs.getId(), studs.getName(), studs.getAge(), studs.getSex());
        }
    }

    /**
     * Displays both student record and student grades.
     *
     * @param students
     * @param subjects
     */
    public void displayStudentGrade(LinkedList<Student> students, String[] subjects) {
        int width = 95;
        System.out.println("=".repeat(width));
        System.out.printf("%55s%n", "Student Record");
        System.out.println("=".repeat(width));
        System.out.println();

        // header
        System.out.printf("%-8s%-22s%-6s%-6s", "ID", "Name", "Age", "Sex");
        for (String subject : subjects) {
            System.out.printf("%-9s", subject);
        }
        System.out.printf("%-8s%n", "Avg");
        System.out.println("-".repeat(width));

        // rows
        for (Student s : students) {
            System.out.printf("%-8s%-22s%-6d%-6s",
                              s.getId(), s.getName(), s.getAge(), s.getSex());
            for (double g : s.getGrades()) {
                System.out.printf("%-9.2f", g);
            }
            System.out.printf("%-8.2f%n", s.getAverage());
        }
    }

    /**
     * This reads the "student.txt" file.
     * Then it stores the read file to {@link LinkedList}
     *
     * @param subjectCount
     * @return LinkedList
     */
    public LinkedList<Student> readFile(int subjectCount) {
        LinkedList<Student> students = new LinkedList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                if (data.length < 4) continue;

                students.add(new Student(
                    data[0].trim(), // Student ID
                    data[1].trim(), // Student Name
                    Integer.parseInt(data[2].trim()), // Student age. converted from string to int
                    data[3].trim(), // Student Sex
                    subjectCount // The amount of subject the student has.
                ));
            }
        } catch (IOException e) {
            System.err.println("File not found.");
        }

        return students;
    }
}

























