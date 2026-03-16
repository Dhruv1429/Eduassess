package EduAssess;

public class RevaluationRequest {

    Student student;
    String reason;

    public RevaluationRequest(Student student, String reason) {
        this.student = student;
        this.reason = reason;
    }

    @Override
    public String toString() {
        return student.name + " (ID: " + student.hallTicketNo + ") - " + reason;
    }
}