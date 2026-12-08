import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final PlacementService placement = new PlacementService();
    private static final ScheduleService schedule = new ScheduleService(placement);
    private static final ReportService reports = new ReportService(placement, schedule);
    public static void main(String[] args) {
        System.out.println("Campus Placement Scheduler started.");
        boolean running = true;
        while (running) {
            running = runMenu();
        }
        sc.close();
    }
    private static boolean runMenu() {
        System.out.println("\n===== CAMPUS PLACEMENT INTERVIEW SCHEDULER =====");
        System.out.println("1. Register company / job role / interview panel");
        System.out.println("2. Add student and placement application");
        System.out.println("3. Add or view interview slots");
        System.out.println("4. Allocate an interview");
        System.out.println("5. Update interview status / reschedule");
        System.out.println("6. Recruiter-wise schedules");
        System.out.println("7. Pending interviews");
        System.out.println("8. Candidate selection summary");
        System.out.println("9. Exit");
        try {
            int choice = number("Enter choice: ");
            switch (choice) {
                case 1: companyMenu(); break;
                case 2: studentMenu(); break;
                case 3: slotMenu(); break;
                case 4: allocate(); break;
                case 5: updateInterview(); break;
                case 6: reports.recruiterSchedule(); break;
                case 7: reports.pendingInterviews(); break;
                case 8: reports.selectionSummary(); break;
                case 9:
                    System.out.println("Thank you!");
                    return false;
                default: System.out.println("Invalid choice.");
            }
        } catch (java.util.NoSuchElementException e) {
            return false;
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date or time. Please use the given format.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return true;
    }
    private static void companyMenu() {
        System.out.println("\n1. Add company\n2. Add job role\n3. Add interview panel");
        System.out.println("4. View companies\n5. View roles\n6. View panels\n7. Search by ID\n8. Back");
        switch (number("Enter choice: ")) {
            case 1:
                int companyId = id("Company ID: ");
                String companyName = name("Company name: ");
                placement.addCompany(new Company(companyId, companyName));
                System.out.println("Company saved.");
                break;
            case 2:
                int roleId = id("Role ID: ");
                int roleCompany = id("Company ID: ");
                String roleName = name("Role name: ");
                double minCgpa = decimal("Minimum CGPA: ");
                placement.addRole(new JobRole(roleId, roleCompany, roleName, minCgpa));
                System.out.println("Job role saved.");
                break;
            case 3:
                int panelId = id("Panel ID: ");
                int panelCompany = id("Company ID: ");
                String panelName = name("Panel name: ");
                placement.addPanel(new InterviewPanel(panelId, panelCompany, panelName));
                System.out.println("Panel saved.");
                break;
            case 4: printList("ID | Company", placement.getCompanies()); break;
            case 5: printList("ID | Company ID | Role | Minimum CGPA", placement.getRoles()); break;
            case 6: printList("ID | Company ID | Panel", placement.getPanels()); break;
            case 7:
                int type = number("1. Company  2. Role  3. Panel: ");
                int key = id("Enter ID: ");
                if (type == 1) {
                    printSearch(placement.getCompany(key));
                } else if (type == 2) {
                    printSearch(placement.getRoleMap().get(key));
                } else if (type == 3) {
                    printSearch(placement.getPanel(key));
                } else System.out.println("Invalid choice.");
                break;
            case 8: break;
            default: System.out.println("Invalid choice.");
        }
    }
    private static void studentMenu() {
        System.out.println("\n1. Add student\n2. Add application\n3. View students\n4. View applications");
        System.out.println("5. View eligible applications\n6. Search by ID\n7. Back");
        switch (number("Enter choice: ")) {
            case 1:
                int newStudentId = id("Student ID: ");
                String studentName = name("Student name: ");
                double cgpa = decimal("CGPA: ");
                placement.addStudent(new Student(newStudentId, studentName, cgpa));
                System.out.println("Student saved.");
                break;
            case 2:
                int appId = id("Application ID: ");
                int studentId = id("Student ID: ");
                int roleId = id("Role ID: ");
                String date = read("Preferred date (yyyy-MM-dd, blank if none): ");
                LocalDate preferredDate = date.isEmpty() ? null : LocalDate.parse(date);
                String window = read("Preferred time window (e.g. 10:00-12:00): ");
                if (window.length() > 30) throw new IllegalArgumentException("Time window is too long");
                placement.addApplication(new PlacementApplication(appId, studentId, roleId, preferredDate, window));
                System.out.println("Application saved.");
                break;
            case 3: printList("ID | Student | CGPA", placement.getStudents()); break;
            case 4: printList("ID | Student ID | Role ID | Preferred date | Time window", placement.getApplications()); break;
            case 5: printList("ID | Student ID | Role ID | Preferred date | Time window", placement.getEligibleApplications()); break;
            case 6:
                int type = number("1. Student  2. Application: ");
                int key = id("Enter ID: ");
                if (type == 1) printSearch(placement.getStudentMap().get(key));
                else if (type == 2) printSearch(placement.getApplicationMap().get(key));
                else System.out.println("Invalid choice.");
                break;
            case 7: break;
            default: System.out.println("Invalid choice.");
        }
    }
    private static void slotMenu() {
        System.out.println("\n1. Add slot\n2. View available slots\n3. View all slots\n4. Search slot\n5. Back");
        String header = "Slot ID | Role ID | Panel ID | Start | End";
        switch (number("Enter choice: ")) {
            case 1:
                int slotId = id("Slot ID: ");
                int roleId = id("Role ID: ");
                int panelId = id("Panel ID: ");
                LocalDateTime start = dateTime("Start time (yyyy-MM-dd HH:mm): ");
                LocalDateTime end = dateTime("End time (yyyy-MM-dd HH:mm): ");
                placement.addSlot(new InterviewSlot(slotId, roleId, panelId, start, end));
                System.out.println("Slot saved.");
                break;
            case 2: printList(header, schedule.getAvailableSlots()); break;
            case 3: printList(header, placement.getSlots()); break;
            case 4: printSearch(placement.getSlotMap().get(id("Slot ID: "))); break;
            case 5: break;
            default: System.out.println("Invalid choice.");
        }
    }
    private static void allocate() {
        printList("Application ID | Student ID | Role ID | Preferred date | Time window", placement.getEligibleApplications());
        printList("Slot ID | Role ID | Panel ID | Start | End", schedule.getAvailableSlots());
        int appId = id("Application ID: ");
        int slotId = id("Slot ID: ");
        try {
            schedule.allocateInterview(appId, slotId);
            System.out.println("Interview scheduled successfully.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Allocation rejected: " + e.getMessage() + ".");
        }
    }
    private static void updateInterview() {
        reports.pendingInterviews();
        System.out.println("\n1. Complete\n2. Cancel\n3. Reschedule\n4. Back");
        int choice = number("Enter choice: ");
        if (choice == 4) return;
        if (choice < 1 || choice > 3) {
            System.out.println("Invalid choice.");
            return;
        }
        int interviewId = id("Interview ID: ");
        switch (choice) {
            case 1:
                int resultChoice = number("1. Selected  2. Not Selected: ");
                if (resultChoice != 1 && resultChoice != 2) {
                    System.out.println("Invalid result.");
                    return;
                }
                String result = resultChoice == 1 ? "Selected" : "Not Selected";
                schedule.completeInterview(interviewId, result);
                System.out.println("Interview marked Completed; result saved: " + result + ".");
                break;
            case 2:
                schedule.cancelInterview(interviewId);
                System.out.println("Interview cancelled.");
                break;
            case 3:
                printList("Slot ID | Role ID | Panel ID | Start | End", placement.getSlots());
                schedule.rescheduleInterview(interviewId, id("New slot ID: "));
                System.out.println("Interview rescheduled successfully.");
                break;
        }
    }
    private static void printList(String header, List<?> items) {
        if (items.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.println(header);
        for (Object item : items) System.out.println(item);
    }
    private static void printSearch(Object item) {
        System.out.println(item == null ? "Record not found." : item);
    }
    private static String read(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
    private static String name(String prompt) {
        String value = read(prompt);
        if (value.isEmpty() || value.length() > 100) {
            throw new IllegalArgumentException("Name must contain 1 to 100 characters");
        }
        return value;
    }
    private static int number(String prompt) {
        try {
            return Integer.parseInt(read(prompt));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Enter a valid whole number");
        }
    }
    private static int id(String prompt) {
        int value = number(prompt);
        if (value <= 0) throw new IllegalArgumentException("ID must be positive");
        return value;
    }
    private static double decimal(String prompt) {
        try {
            return Double.parseDouble(read(prompt));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Enter a valid number");
        }
    }
    private static LocalDateTime dateTime(String prompt) {
        return LocalDateTime.parse(read(prompt).replace(' ', 'T'));
    }
}
