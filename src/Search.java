/**
* This code will be explained by James Canlas"
*
* @author James Canlas
* @author Renz Christian Brobio
*/
import java.util.LinkedList;

public class Search {


    /**
     * Linear Search by ID
     *
     * @param students
     * @param id
     * @return
     */
    public Student linearSearchById(LinkedList<Student> students, String id) {
        for (Student stud : students) {
            if (stud.getId().equalsIgnoreCase(id)) return stud;
        }

        return null;
    }

    /**
     * Linear Search by Name
     *
     * @param students
     * @param name
     * @return
     */
    public Student linearSearchByName(LinkedList<Student> students, String name) {
        for (Student stud : students) {
            if (stud.getName().equalsIgnoreCase(name)) return stud;
        }

        return null;
    }

    // BINARY SEARCH
    /**
     * Binary Search by ID
     *
     * @param students
     * @param id
     * @return
     */
    public Student binarySearchById(LinkedList<Student> students, String id) {
        return binarySearch(sortedCopy(students, true), id, true);
    }

    /**
     * Binary Search by Name
     *
     * @param students
     * @param name
     * @return
     */
    public Student binarySearchByName(LinkedList<Student> students, String name) {
        return binarySearch(sortedCopy(students, false), name, false);
    }

    /**
     * The core binary search. This is the logic.
     *
     * @param sorted
     * @param key
     * @param byId
     * @return
     */
    private Student binarySearch(LinkedList<Student> sorted, String key, boolean byId) {
        int low = 0, high = sorted.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            Student midStudent = sorted.get(mid);
            String midValue = byId ? midStudent.getId() : midStudent.getName();

            int cmp = midValue.compareToIgnoreCase(key);

            if (cmp == 0) return midStudent;
            else if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }

        return null;
    }

    /**
     * This sort is used for binary search. It uses Insertion Sort algorithm.
     *
     * @param students
     * @param byId
     * @return
     */
    private LinkedList<Student> sortedCopy(LinkedList<Student> students, boolean byId) {
        LinkedList<Student> sorted = new LinkedList<>();
        for (Student s : students) sorted.add(s);    // copy, so the original order stays safe

        for (int i = 1; i < sorted.size(); i++) {
            Student current = sorted.get(i);
            int j = i - 1;

            while (j >= 0 && compare(sorted.get(j), current, byId) > 0) {
                sorted.set(j + 1, sorted.get(j));    // shift right
                j--;
            }
            sorted.set(j + 1, current);              // drop into place
        }
        return sorted;
    }

    /**
     * Comparing others
     *
     * @param a
     * @param b
     * @param byId
     * @return
     */
    private int compare(Student a, Student b, boolean byId) {
        if (byId) return a.getId().compareToIgnoreCase(b.getId());
        return a.getName().compareToIgnoreCase(b.getName());
    }

    // ---------- DISPLAY (unchanged) ----------
    public void displayResult(Student s) {
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Found: " + s.getId() + " | " + s.getName()
                           + " | " + s.getAge() + " | " + s.getSex()
                           + " | Average: " + String.format("%.2f", s.getAverage()));
    }
}






















