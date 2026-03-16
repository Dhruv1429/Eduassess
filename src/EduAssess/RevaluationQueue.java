package EduAssess;

import java.util.LinkedList;
import java.util.Queue;

public class RevaluationQueue {

    private Queue<RevaluationRequest> queue = new LinkedList<>();

    public void addRequest(Student s, String reason) {

        queue.offer(new RevaluationRequest(s, reason));

        System.out.println("Revaluation requested for: " + s.name);
    }

    public void processRequest() {

        if (queue.isEmpty()) {

            System.out.println("No revaluation requests.");
            return;
        }

        RevaluationRequest req = queue.poll();

        Student s = req.student;

        System.out.println("Processing revaluation for " + s.name);

        s.marks += 5;

        System.out.println("Marks updated to: " + s.marks);
    }
}