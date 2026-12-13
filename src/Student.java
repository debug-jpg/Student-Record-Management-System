/**
* This code will be explained by Jhon Michael Capiz"
*
* @author Jhon Michael Capiz
*/

public class Student {
    private String id;
    private String name;
    private int age;
    private String sex;
    private double[] grades;

    public Student(String id, String name, int age, String sex, int subjects) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.grades = new double[subjects];
    }

    public void setGrade(int subjectIndex,  double grade) {
        grades[subjectIndex] = grade;
    }

    public double getAverage() {
        double sum = 0;
        for (double myGrade : grades) sum += myGrade;
        return sum / grades.length;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getSex() {
        return sex;
    }

    public double[] getGrades() {
        return grades;
    }
}
