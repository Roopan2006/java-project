import java.util.*;
import java.time.LocalDate;

class Student {
    String id;
    String name;
    boolean isPresent;

    Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.isPresent = false;
    }
}

public class AttendanceSystem {

    static List<Student> students = new ArrayList<>();
    static Map<String, Map<String, String>> attendanceRecords = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample students (you can add from user input too)
        students.add(new Student("S001", "John Doe"));
        students.add(new Student("S002", "Jane Smith"));
        students.add(new Student("S003", "Ali Khan"));

        while (true) {
            System.out.println("\n=== STUDENT ATTENDANCE SYSTEM ===");
            System.out.println("1. Mark Attendance");
            System.out.println("2. View Attendance Records");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    markAttendance(sc);
                    break;
                case 2:
                    viewAttendance();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice, try again!");
            }
        }
    }

    static void markAttendance(Scanner sc) {
        String today = LocalDate.now().toString();
        Map<String, String> todayAttendance = new HashMap<>();

        System.out.println("\nMark attendance for " + today);
        for (Student s : students) {
            System.out.print("Is " + s.name + " present? (y/n): ");
            String input = sc.nextLine().trim().toLowerCase();
            String status = (input.equals("y")) ? "Present" : "Absent";
            todayAttendance.put(s.id, status);
        }

        attendanceRecords.put(today, todayAttendance);
        System.out.println("\nAttendance recorded successfully for " + today);
    }

    static void viewAttendance() {
        if (attendanceRecords.isEmpty()) {
            System.out.println("\nNo attendance records found!");
            return;
        }

        System.out.println("\n=== Attendance Records ===");
        for (String date : attendanceRecords.keySet()) {
            System.out.println("\nDate: " + date);
            Map<String, String> daily = attendanceRecords.get(date);
            for (Student s : students) {
                String status = daily.getOrDefault(s.id, "N/A");
                System.out.println(s.id + " - " + s.name + " : " + status);
            }
        }
    }
}
