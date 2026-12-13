import java.util.LinkedList;

public class Student {
    int id;
    String name;
    int age;
    String gender;
    LinkedList<Double> grades = new LinkedList<>();

    public Student(int id, String name, int age, String gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public double getAverage() {
        if (grades.isEmpty()) {
            return -1;
        }
        double total = 0;
        for (Double grade : grades) {
            total = total + grade;
        }
        return total / grades.size();
    }

    public void showDetails() {
        System.out.println(id + "\t" + name + "\t" + age + "\t" + gender);
    }

    public void showResult() {
        System.out.print(id + "\t" + name + "\t");
        if (grades.isEmpty()) {
            System.out.println("No grades");
        } else {
            System.out.println(getAverage());
        }
    }
}
