/**
* This code will be explained by Kevin Carl Cal"
*
* @author Kevin Carl Cal
* @author Renz Christian Brobio
*/

import java.util.LinkedList;

public class Ranking {
    /**
     * Sort by Average
     *
     * @param students
     * @return
     */
    public LinkedList<Student> sortByAverage(LinkedList<Student> students) {
        LinkedList<Student> sorted = copyOf(students);

        for (int i = 1; i < sorted.size(); i++) {
            Student current = sorted.get(i);
            int j = i - 1;

            while (j >= 0 && sorted.get(j).getAverage() < current.getAverage()) {
                sorted.set(j + 1, sorted.get(j));
                j--;
            }
            sorted.set(j + 1, current);
        }

        return sorted;
    }

    // ASCENDING BY NAME
    /**
     * Sort by Name
     *
     * @param students
     * @return
     */
    public LinkedList<Student> sortByName(LinkedList<Student> students) {
        LinkedList<Student> sorted = copyOf(students);

        for (int i = 1; i < sorted.size(); i++) {
            Student current = sorted.get(i);
            int j = i - 1;

            while (j >= 0 && sorted.get(j).getName().compareToIgnoreCase(current.getName()) > 0) {
                sorted.set(j + 1, sorted.get(j));
                j--;
            }
            sorted.set(j + 1, current);
        }

        return sorted;
    }

    // Top N
    public void displayTopN(LinkedList<Student> students, int n) {
        if (students.isEmpty()) {
            System.out.println("No students to rank.");
            return;
        }

        if (n <= 0) {
            System.out.println("N must at least be 1.");
            return;
        }

        if (n > students.size()) n = students.size();

        LinkedList<Student> ranked = sortByAverage(students);
        LinkedList<Student> top = new LinkedList<>();
        for (int i = 0; i < n; i++) top.add(ranked.get(i));

        displayRanking(top, "Top " + n + " Students");
    }

    // DISPLAY
    public void displayRanking(LinkedList<Student> list, String title) {
        System.out.println("\n" + "=".repeat(50));
        System.out.printf("%32s%n", title);
        System.out.println("=".repeat(50));
        System.out.printf("%-6s%-8s%-24s%s%n", "Rank", "ID", "Name", "Average");
        System.out.println("-".repeat(50));

        int rank = 1;
        for (Student s : list) {
            System.out.printf("%-6d%-8s%-24s%.2f%n",
                              rank++, s.getId(), s.getName(), s.getAverage());
        }
    }

    // HELPER
    private LinkedList<Student> copyOf(LinkedList<Student> students) {
        LinkedList<Student> copy = new LinkedList<>();
        for (Student s : students) {
            copy.add(s);
        }

        return copy;
    }
}
