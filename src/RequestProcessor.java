/**
* This code will be explained by Renz Christian Brobio"
*
* @author Renz Christian Brobio
*/

import java.util.LinkedList;
import java.util.Queue;

public class RequestProcessor {
    private Queue<Student> queue = new LinkedList<>();
    private GradeManager gradeManager;

    public RequestProcessor(GradeManager gradeManager) {
        this.gradeManager = gradeManager;
    }

    public void addRequest(Student student) {
        queue.offer(student);
        System.out.println(student.getName() + " added to the queue. (Position: " + queue.size() + ")");
    }

    public void processNext() {
        Student current = queue.poll();

        if (current == null) {
            System.out.println("No request to process.");
        }

        System.out.println("Now processing: " + current.getName());
    }

    public void processAll() {
        while (!queue.isEmpty()) processNext();
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty.");
        }

        System.out.println("Waiting in queue:");
        int pos = 1;
        for (Student stud : queue) {
            System.out.println(pos++ + ". " + stud.getName());
        }
    }
}
