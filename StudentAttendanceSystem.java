import java.util.*;

public class StudentAttendanceSystem {

    static Scanner sc = new Scanner(System.in);

    // Core data structures
    static HashMap<String, User> users = new HashMap<>();
    static ArrayList<AttendanceRecord> attendanceRecords = new ArrayList<>();
    static LinkedList<Feedback> feedbackList = new LinkedList<>();
    static ArrayDeque<String> recentActivities = new ArrayDeque<>();

    public static void main(String[] args) {
        loadDefaultUsers();
        mainMenu();
    }

    // ================= MAIN MENU =================
    static void mainMenu() {
        while (true) {
            System.out.println("\n==================================================");
            System.out.println("      STUDENT ATTENDANCE TRACKING SYSTEM");
            System.out.println("==================================================");
            System.out.println("1. Login");
            System.out.println("2. Show Default Users");
            System.out.println("3. View Recent Activities");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    showDefaultUsers();
                    break;
                case 3:
                    showRecentActivities();
                    break;
                case 4:
                    System.out.println("Exiting system...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ================= LOGIN =================
    static void login() {
        System.out.print("Enter username: ");
        String username = sc.next();

        System.out.print("Enter password: ");
        String password = sc.next();

        System.out.print("Enter role (admin/faculty/student): ");
        String role = sc.next().toLowerCase();

        User user = users.get(username);

        if (user != null && user.password.equals(password) && user.role.equals(role)) {
            System.out.println("Login successful.");
            addRecentActivity("Login: " + username + " as " + role);

            switch (role) {
                case "admin":
                    adminMenu();
                    break;
                case "faculty":
                    facultyMenu();
                    break;
                case "student":
                    studentMenu(user);
                    break;
                default:
                    System.out.println("Invalid role.");
            }
        } else {
            System.out.println("Invalid username, password, or role.");
        }
    }

    // ================= ADMIN MENU =================
    static void adminMenu() {
        while (true) {
            System.out.println("\n================ ADMIN DASHBOARD ================");
            System.out.println("1. View Total Students");
            System.out.println("2. View Total Faculty");
            System.out.println("3. View All Attendance Records");
            System.out.println("4. View Attendance Summary");
            System.out.println("5. View All Feedback");
            System.out.println("6. Search Student");
            System.out.println("7. Sort Students by Roll Number");
            System.out.println("8. Logout");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    viewTotalStudents();
                    break;
                case 2:
                    viewTotalFaculty();
                    break;
                case 3:
                    viewAllAttendanceRecords();
                    break;
                case 4:
                    viewAttendanceSummaryAll();
                    break;
                case 5:
                    viewAllFeedback();
                    break;
                case 6:
                    searchStudent();
                    break;
                case 7:
                    sortStudentsByRoll();
                    break;
                case 8:
                    System.out.println("Admin logged out.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ================= FACULTY MENU =================
    static void facultyMenu() {
        while (true) {
            System.out.println("\n================ FACULTY DASHBOARD ================");
            System.out.println("1. Mark Attendance");
            System.out.println("2. Update Attendance");
            System.out.println("3. Delete Attendance Record");
            System.out.println("4. View All Attendance Records");
            System.out.println("5. Search Student");
            System.out.println("6. Sort Attendance by Date");
            System.out.println("7. Logout");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    markAttendance();
                    break;
                case 2:
                    updateAttendance();
                    break;
                case 3:
                    deleteAttendance();
                    break;
                case 4:
                    viewAllAttendanceRecords();
                    break;
                case 5:
                    searchStudent();
                    break;
                case 6:
                    sortAttendanceByDate();
                    break;
                case 7:
                    System.out.println("Faculty logged out.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ================= STUDENT MENU =================
    static void studentMenu(User student) {
        while (true) {
            System.out.println("\n================ STUDENT DASHBOARD ================");
            System.out.println("1. View Attendance Summary");
            System.out.println("2. View Attendance History");
            System.out.println("3. Submit Feedback");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    viewStudentSummary(student);
                    break;
                case 2:
                    viewStudentHistory(student);
                    break;
                case 3:
                    submitFeedback(student);
                    break;
                case 4:
                    System.out.println("Student logged out.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ================= DEFAULT USERS =================
    static void loadDefaultUsers() {
        users.put("admin", new User("System Admin", "admin", "admin123", "admin", "-"));
        users.put("faculty", new User("Faculty Member", "faculty", "faculty123", "faculty", "-"));

        users.put("rahul", new User("Rahul", "rahul", "123", "student", "101"));
        users.put("priya", new User("Priya", "priya", "123", "student", "102"));
        users.put("amit", new User("Amit", "amit", "123", "student", "103"));
        users.put("hasini", new User("Hasini", "hasini", "123", "student", "104"));
    }

    static void showDefaultUsers() {
        System.out.println("\nDefault Login Details");
        System.out.println("Admin   -> username: admin   password: admin123   role: admin");
        System.out.println("Faculty -> username: faculty password: faculty123 role: faculty");
        System.out.println("Student -> username: rahul   password: 123        role: student");
        System.out.println("Student -> username: priya   password: 123        role: student");
        System.out.println("Student -> username: amit    password: 123        role: student");
        System.out.println("Student -> username: hasini  password: 123        role: student");
    }

    // ================= ADMIN FEATURES =================
    static void viewTotalStudents() {
        int count = 0;
        for (User user : users.values()) {
            if (user.role.equals("student")) {
                count++;
            }
        }
        System.out.println("Total Students: " + count);
    }

    static void viewTotalFaculty() {
        int count = 0;
        for (User user : users.values()) {
            if (user.role.equals("faculty")) {
                count++;
            }
        }
        System.out.println("Total Faculty: " + count);
    }

    static void viewAttendanceSummaryAll() {
        ArrayList<User> students = getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\nAttendance Summary of All Students");
        System.out.println("--------------------------------------------------------------");

        for (User student : students) {
            Summary s = calculateSummary(student.username);
            System.out.printf("Roll: %s | Name: %s | Total: %d | Present: %d | Absent: %d | Late: %d | Percent: %.2f%%\n",
                    student.rollNo, student.name, s.total, s.present, s.absent, s.late, s.percentage);
        }
    }

    static void viewAllFeedback() {
        if (feedbackList.isEmpty()) {
            System.out.println("No feedback submitted yet.");
            return;
        }

        System.out.println("\nAll Feedback");
        System.out.println("--------------------------------------------------------------");
        int i = 1;
        for (Feedback f : feedbackList) {
            System.out.println("Feedback #" + i++);
            System.out.println("Student : " + f.studentName);
            System.out.println("Faculty : " + f.facultyName);
            System.out.println("Rating  : " + f.rating + "/5");
            System.out.println("Message : " + f.message);
            System.out.println("--------------------------------------------------------------");
        }
    }

    // ================= FACULTY FEATURES =================
    static void markAttendance() {
        sc.nextLine();

        System.out.print("Enter date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        System.out.print("Enter hour (example: 1st Hour): ");
        String hour = sc.nextLine();

        System.out.print("Enter subject: ");
        String subject = sc.nextLine();

        ArrayList<User> students = getStudentsSortedByRoll();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (User student : students) {
            System.out.print("Enter status for " + student.name + " (" + student.rollNo + ") [Present/Absent/Late]: ");
            String status = sc.nextLine().trim();

            while (!isValidStatus(status)) {
                System.out.print("Invalid status. Enter Present/Absent/Late: ");
                status = sc.nextLine().trim();
            }

            removeExistingRecord(student.username, date, hour, subject);

            attendanceRecords.add(new AttendanceRecord(
                    student.username,
                    student.name,
                    student.rollNo,
                    date,
                    hour,
                    subject,
                    capitalize(status)
            ));
        }

        addRecentActivity("Attendance marked for " + date + " / " + hour + " / " + subject);
        System.out.println("Attendance saved successfully.");
    }

    static void updateAttendance() {
        sc.nextLine();

        System.out.print("Enter student username: ");
        String username = sc.nextLine();

        System.out.print("Enter date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        System.out.print("Enter hour: ");
        String hour = sc.nextLine();

        System.out.print("Enter subject: ");
        String subject = sc.nextLine();

        boolean found = false;

        for (AttendanceRecord record : attendanceRecords) {
            if (record.username.equals(username)
                    && record.date.equals(date)
                    && record.hour.equalsIgnoreCase(hour)
                    && record.subject.equalsIgnoreCase(subject)) {

                System.out.print("Enter new status [Present/Absent/Late]: ");
                String newStatus = sc.nextLine().trim();

                while (!isValidStatus(newStatus)) {
                    System.out.print("Invalid status. Enter Present/Absent/Late: ");
                    newStatus = sc.nextLine().trim();
                }

                record.status = capitalize(newStatus);
                found = true;
                addRecentActivity("Attendance updated for " + username);
                System.out.println("Attendance updated successfully.");
                break;
            }
        }

        if (!found) {
            System.out.println("Record not found.");
        }
    }

    static void deleteAttendance() {
        sc.nextLine();

        System.out.print("Enter student username: ");
        String username = sc.nextLine();

        System.out.print("Enter date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        System.out.print("Enter hour: ");
        String hour = sc.nextLine();

        System.out.print("Enter subject: ");
        String subject = sc.nextLine();

        Iterator<AttendanceRecord> iterator = attendanceRecords.iterator();
        boolean found = false;

        while (iterator.hasNext()) {
            AttendanceRecord record = iterator.next();
            if (record.username.equals(username)
                    && record.date.equals(date)
                    && record.hour.equalsIgnoreCase(hour)
                    && record.subject.equalsIgnoreCase(subject)) {
                iterator.remove();
                found = true;
                addRecentActivity("Attendance deleted for " + username);
                System.out.println("Attendance record deleted.");
                break;
            }
        }

        if (!found) {
            System.out.println("Record not found.");
        }
    }

    static void viewAllAttendanceRecords() {
        if (attendanceRecords.isEmpty()) {
            System.out.println("No attendance records found.");
            return;
        }

        System.out.println("\nAll Attendance Records");
        System.out.println("--------------------------------------------------------------");
        for (AttendanceRecord record : attendanceRecords) {
            System.out.println(record.date + " | " + record.hour + " | " + record.subject + " | "
                    + record.rollNo + " | " + record.studentName + " | " + record.status);
        }
    }

    static void sortAttendanceByDate() {
        attendanceRecords.sort(Comparator
                .comparing((AttendanceRecord a) -> parseDateValue(a.date))
                .thenComparing(a -> a.hour)
                .thenComparing(a -> a.rollNo));

        System.out.println("Attendance records sorted by date.");
        viewAllAttendanceRecords();
    }

    // ================= STUDENT FEATURES =================
    static void viewStudentSummary(User student) {
        Summary s = calculateSummary(student.username);

        System.out.println("\nAttendance Summary");
        System.out.println("Name       : " + student.name);
        System.out.println("Roll No    : " + student.rollNo);
        System.out.println("Total      : " + s.total);
        System.out.println("Present    : " + s.present);
        System.out.println("Absent     : " + s.absent);
        System.out.println("Late       : " + s.late);
        System.out.printf("Percentage : %.2f%%\n", s.percentage);

        if (s.total == 0) {
            System.out.println("No attendance records found.");
        } else if (s.percentage < 75.0) {
            int needed = (int) Math.ceil((0.75 * s.total - s.present) / 0.25);
            if (needed < 0) {
                needed = 0;
            }
            System.out.println("Warning: Attendance below 75%");
            System.out.println("Need " + needed + " more continuous present classes to reach 75%");
        } else {
            System.out.println("Good attendance.");
        }
    }

    static void viewStudentHistory(User student) {
        ArrayList<AttendanceRecord> studentHistory = new ArrayList<>();

        for (AttendanceRecord record : attendanceRecords) {
            if (record.username.equals(student.username)) {
                studentHistory.add(record);
            }
        }

        if (studentHistory.isEmpty()) {
            System.out.println("No attendance history found.");
            return;
        }

        studentHistory.sort(Comparator
                .comparing((AttendanceRecord a) -> parseDateValue(a.date))
                .thenComparing(a -> a.hour));

        System.out.println("\nAttendance History");
        System.out.println("--------------------------------------------------------------");
        for (AttendanceRecord record : studentHistory) {
            System.out.println(record.date + " | " + record.hour + " | " + record.subject + " | " + record.status);
        }
    }

    static void submitFeedback(User student) {
        sc.nextLine();

        System.out.print("Enter faculty name: ");
        String facultyName = sc.nextLine();

        System.out.print("Enter rating (1 to 5): ");
        int rating = readInt();

        while (rating < 1 || rating > 5) {
            System.out.print("Invalid rating. Enter between 1 and 5: ");
            rating = readInt();
        }

        sc.nextLine();
        System.out.print("Enter feedback message: ");
        String message = sc.nextLine().trim();

        if (message.isEmpty()) {
            System.out.println("Feedback cannot be empty.");
            return;
        }

        feedbackList.addFirst(new Feedback(student.name, facultyName, rating, message));
        addRecentActivity("Feedback submitted by " + student.username);
        System.out.println("Feedback submitted successfully.");
    }

    // ================= SEARCH / SORT =================
    static void searchStudent() {
        sc.nextLine();
        System.out.print("Enter student name, roll number, or username to search: ");
        String key = sc.nextLine().toLowerCase();

        boolean found = false;

        for (User user : users.values()) {
            if (user.role.equals("student")) {
                if (user.name.toLowerCase().contains(key)
                        || user.rollNo.toLowerCase().contains(key)
                        || user.username.toLowerCase().contains(key)) {
                    System.out.println("Found -> Name: " + user.name + ", Roll: " + user.rollNo + ", Username: " + user.username);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    static void sortStudentsByRoll() {
        ArrayList<User> students = getStudentsSortedByRoll();

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\nStudents Sorted by Roll Number");
        System.out.println("--------------------------------------------------------------");
        for (User student : students) {
            System.out.println("Roll: " + student.rollNo + " | Name: " + student.name + " | Username: " + student.username);
        }
    }

    // ================= HELPERS =================
    static ArrayList<User> getAllStudents() {
        ArrayList<User> students = new ArrayList<>();
        for (User user : users.values()) {
            if (user.role.equals("student")) {
                students.add(user);
            }
        }
        return students;
    }

    static ArrayList<User> getStudentsSortedByRoll() {
        ArrayList<User> students = getAllStudents();
        students.sort(Comparator.comparing(a -> a.rollNo));
        return students;
    }

    static Summary calculateSummary(String username) {
        int total = 0;
        int present = 0;
        int absent = 0;
        int late = 0;

        for (AttendanceRecord record : attendanceRecords) {
            if (record.username.equals(username)) {
                total++;
                if (record.status.equalsIgnoreCase("Present")) {
                    present++;
                } else if (record.status.equalsIgnoreCase("Absent")) {
                    absent++;
                } else if (record.status.equalsIgnoreCase("Late")) {
                    late++;
                    present++;
                }
            }
        }

        double percentage = total == 0 ? 0.0 : (present * 100.0) / total;
        return new Summary(total, present, absent, late, percentage);
    }

    static void removeExistingRecord(String username, String date, String hour, String subject) {
        Iterator<AttendanceRecord> iterator = attendanceRecords.iterator();
        while (iterator.hasNext()) {
            AttendanceRecord record = iterator.next();
            if (record.username.equals(username)
                    && record.date.equals(date)
                    && record.hour.equalsIgnoreCase(hour)
                    && record.subject.equalsIgnoreCase(subject)) {
                iterator.remove();
            }
        }
    }

    static boolean isValidStatus(String status) {
        return status.equalsIgnoreCase("Present")
                || status.equalsIgnoreCase("Absent")
                || status.equalsIgnoreCase("Late");
    }

    static int parseDateValue(String date) {
        // Converts dd-mm-yyyy to yyyymmdd for sorting
        try {
            String[] parts = date.split("-");
            if (parts.length != 3) return 0;
            String dd = parts[0];
            String mm = parts[1];
            String yyyy = parts[2];
            return Integer.parseInt(yyyy + mm + dd);
        } catch (Exception e) {
            return 0;
        }
    }

    static void addRecentActivity(String activity) {
        recentActivities.addFirst(activity);
        if (recentActivities.size() > 10) {
            recentActivities.removeLast();
        }
    }

    static void showRecentActivities() {
        if (recentActivities.isEmpty()) {
            System.out.println("No recent activities.");
            return;
        }

        System.out.println("\nRecent Activities");
        System.out.println("--------------------------------------------------------------");
        for (String activity : recentActivities) {
            System.out.println(activity);
        }
    }

    static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid integer: ");
            sc.next();
        }
        return sc.nextInt();
    }

    static String capitalize(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        text = text.toLowerCase();
        return Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }

    // ================= CLASSES =================
    static class User {
        String name;
        String username;
        String password;
        String role;
        String rollNo;

        User(String name, String username, String password, String role, String rollNo) {
            this.name = name;
            this.username = username;
            this.password = password;
            this.role = role;
            this.rollNo = rollNo;
        }
    }

    static class AttendanceRecord {
        String username;
        String studentName;
        String rollNo;
        String date;
        String hour;
        String subject;
        String status;

        AttendanceRecord(String username, String studentName, String rollNo,
                         String date, String hour, String subject, String status) {
            this.username = username;
            this.studentName = studentName;
            this.rollNo = rollNo;
            this.date = date;
            this.hour = hour;
            this.subject = subject;
            this.status = status;
        }
    }

    static class Feedback {
        String studentName;
        String facultyName;
        int rating;
        String message;

        Feedback(String studentName, String facultyName, int rating, String message) {
            this.studentName = studentName;
            this.facultyName = facultyName;
            this.rating = rating;
            this.message = message;
        }
    }

    static class Summary {
        int total;
        int present;
        int absent;
        int late;
        double percentage;

        Summary(int total, int present, int absent, int late, double percentage) {
            this.total = total;
            this.present = present;
            this.absent = absent;
            this.late = late;
            this.percentage = percentage;
        }
    }
}