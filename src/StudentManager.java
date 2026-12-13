/**
* This code will be explained by Jhon Michael Capiz"
*
* @author Jhon Michael Capiz
*/
import java.io.*;
import java.util.LinkedList;

public class StudentManager {
    String file;

    public StudentManager(String file) {
        this.file = file;
    }
    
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

    public LinkedList<Student> readFile(int subjectCount) {
        LinkedList<Student> students = new LinkedList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                if (data.length < 4) continue;

                students.add(new Student(
                    data[0].trim(), data[1].trim(),
                    Integer.parseInt(data[2].trim()),
                    data[3].trim(),
                    subjectCount
                ));
            }
        } catch (IOException e) {
            System.err.println("File not found.");
        }

        return students;
    }
}

























