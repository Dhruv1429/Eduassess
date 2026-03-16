package EduAssess;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EduAssessSystem system = new EduAssessSystem();
        EvaluationStack stack = new EvaluationStack();
        RevaluationQueue reval = new RevaluationQueue();
        RankManager rank = new RankManager();

        List<Student> list = new ArrayList<>();

        while (true) {

            System.out.println("\n===== EduAssess System =====");
            System.out.println("1 Add Student");
            System.out.println("2 Enter Marks");
            System.out.println("3 Undo Marks");
            System.out.println("4 Request Revaluation");
            System.out.println("5 Process Revaluation");
            System.out.println("6 Show Students");
            System.out.println("7 Show Top Rankers");
            System.out.println("8 Export CSV Report");
            System.out.println("9 Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Subject: ");
                    String sub = sc.nextLine();

                    Student s = new Student(id, name, sub, 0);

                    system.registerStudent(s);

                    list.add(s);

                    break;

                case 2:

                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    Student st = system.getStudent(sid);

                    if (st != null)
                        stack.updateMarks(st, marks);
                    else
                        System.out.println("Student not found");

                    break;

                case 3:

                    stack.undo();

                    break;

                case 4:

                    System.out.print("Enter ID: ");
                    int rid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Reason: ");
                    String reason = sc.nextLine();

                    Student sr = system.getStudent(rid);

                    if (sr != null)
                        reval.addRequest(sr, reason);
                    else
                        System.out.println("Student not found");

                    break;

                case 5:

                    reval.processRequest();

                    break;

                case 6:

                    system.showStudents();

                    break;

               
                case 7:

                    System.out.println("\n==============================");
                    System.out.println("        TOP RANKERS");
                    System.out.println("==============================");

                    rank.displayTopRankers(list, 3);

                    break;
                   
                   

                case 8:

                    system.exportReportToCSV(list, "EduAssess_Report.csv");

                    break;

                case 9:

                    System.exit(0);

                default:

                    System.out.println("Invalid option");
            }
        }
    }
}