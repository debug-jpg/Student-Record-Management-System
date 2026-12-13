/**
* This code will be explained by Renz Christian Brobio"
*
* @author Renz Christian Brobio
*/

import java.util.LinkedList;
import java.util.Queue;

public class RequestProcessor {
    private Queue<Student> queue = new LinkedList<>();

    /**
     * Adds a request using {@link Queue}
     *
     * @param student
     */
    public void addRequest(Student student) {
        if (!student.hasPending()) {
            System.out.println(student.getName() + " has no grades to encode. Skipped.");
            return;
        }

        if (student.isQueued()) {
            System.out.println(student.getName() + " is already queued.");
            return;
        }

        queue.offer(student);
        student.setQueued(true);
        System.out.println(student.getName() + " added to the queue. (Position: " + queue.size() + ")");
    }

    /**
     * Puts the requested grade to the grade of the student.
     */
    public void processNext() {
        Student current = queue.poll();

        if (current == null) {
            System.out.println("No request to process.");
        }
        else {
            current.commitGrades();
            current.setQueued(false);
            System.out.println("Now processing: " + current.getName());
        }
    }

    /**
     * Process everything inside the {@link Queue}
     */
    public void processAll() {
        while (!queue.isEmpty()) processNext();
    }

    /**
     * Displays the current {@link Queue} status.
     */
    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty.");
        }
        else {
            System.out.println("Waiting in queue:");
            int pos = 1;
            for (Student stud : queue) {
                System.out.println(pos++ + ". " + stud.getName());
            }
        }
    }
}
