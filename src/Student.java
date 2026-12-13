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

    // Brobio will explain from here
    private double[] pendingGrades;
    private boolean hasPending = false;
    private boolean queued = false;
    // Brobio will explain to here

    public Student(String id, String name, int age, String sex, int subjects) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.grades = new double[subjects];
        this.pendingGrades = new double[subjects];
    }

    public void setGrade(int subjectIndex,  double grade) {
        grades[subjectIndex] = grade;
    }

    public double getAverage() {
        double sum = 0;
        for (double myGrade : grades) sum += myGrade;
        return sum / grades.length;
    }

    // Brobio will explain from here.
    public void setPendingGrades(int subjectIndex, double grade) {
        pendingGrades[subjectIndex] = grade;
        hasPending = true;
    }

    public void commitGrades() {
        System.arraycopy(pendingGrades, 0, grades, 0, grades.length);
        hasPending = false;
    }

    public boolean hasPending() { return hasPending; }
    public boolean isQueued() { return queued; }
    public void setQueued(boolean queued) {
        this.queued = queued;
    }
    // Brobio will explain to here.

    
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
