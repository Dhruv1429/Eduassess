package EduAssess;

public class Student {

    int hallTicketNo;
    String name;
    String subjectCode;
    int marks;

    // Constructor
    public Student(int hallTicketNo, String name, String subjectCode, int marks) {

        this.hallTicketNo = hallTicketNo;
        this.name = name;
        this.subjectCode = subjectCode;
        this.marks = marks;
    }

    @Override
    public String toString() {

        return name + " (ID: " + hallTicketNo + ") - "
                + subjectCode + ": " + marks + " marks";
    }
}