package EduAssess;

import java.util.Stack;

public class EvaluationStack {

    private Stack<MarkChange> history = new Stack<>();

    public void updateMarks(Student s, int newMarks) {

        history.push(new MarkChange(s, s.marks));

        s.marks = newMarks;

        System.out.println("Marks updated for " + s.name + " → " + newMarks);
    }

    public void undo() {

        if (!history.isEmpty()) {

            MarkChange change = history.pop();

            change.student.marks = change.oldMarks;

            System.out.println("Undo successful. Restored marks of "
                    + change.student.name + " to " + change.oldMarks);

        } else {

            System.out.println("Nothing to undo.");

        }
    }
}