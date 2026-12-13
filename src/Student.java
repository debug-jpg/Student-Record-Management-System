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

    // Initializes the variables.
    public Student(String id, String name, int age, String sex, int subjects) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.grades = new double[subjects];
        this.pendingGrades = new double[subjects];
    }

    /**
     * Average of the grade.
     *
     * @return double
     */
    public double getAverage() {
        double sum = 0;
        for (double myGrade : grades) sum += myGrade;
        return sum / grades.length;
    }

    // Brobio will explain from here.
    /**
     * Set the grades temporarily here until processed.
     *
     * @param subjectIndex
     * @param grade
     */
    public void setPendingGrades(int subjectIndex, double grade) {
        pendingGrades[subjectIndex] = grade;
        hasPending = true;
    }

    /**
     * Processed grades will be stored here and connects to the students.
     */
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

    // Getters. It gets the value of the privatized variables.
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
