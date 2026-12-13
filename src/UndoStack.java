import java.util.Stack;

public class UndoStack {
    static Stack<Student> stack = new Stack<>();

    public static void save(Student s) {
        stack.push(s);
    }

    public static void undo() {
        if (stack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        Student s = stack.pop();
        s.grades.clear();
        System.out.println("Removed the grades of " + s.name + ".");
        System.out.println("Actions left to undo: " + stack.size());
    }
}
