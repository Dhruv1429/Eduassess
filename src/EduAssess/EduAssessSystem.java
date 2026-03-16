package EduAssess;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.PriorityQueue;

public class EduAssessSystem {

    private Map<Integer, Student> database = new HashMap<>();

    public void registerStudent(Student s) {

        database.put(s.hallTicketNo, s);

        System.out.println("Student added: " + s.name);
    }

    public Student getStudent(int id) {

        return database.get(id);
    }

    public void showStudents() {

        if (database.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student s : database.values()) {
            System.out.println(s);
        }
    }

    public void exportReportToCSV(List<Student> list, String filename) {

        try {

            PrintWriter writer = new PrintWriter(new FileWriter(filename));

            writer.println("Rank,ID,Name,Marks");

            PriorityQueue<Student> maxHeap =
                    new PriorityQueue<>((a,b) -> b.marks - a.marks);

            maxHeap.addAll(list);

            int rank = 1;

            while (!maxHeap.isEmpty()) {

                Student s = maxHeap.poll();

                writer.println(rank + "," + s.hallTicketNo + "," + s.name + "," + s.marks);

                rank++;
            }

            writer.close();

            System.out.println("CSV file generated: " + filename);

        } catch (Exception e) {

            System.out.println("Error creating CSV file");

        }
    }
}