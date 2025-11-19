import CourseManagement.CourseManagementModule;
import UserManagement.*;
import Utilities.Utility;

/**
 * UCMS (University Course Management System)
 * ---------------------------------------------------------
 * This class represents the UCMS application.
 * It provides a command-line interface (CLI) for users to select their roles
 * (Admin, Lecturer, or Student) and access corresponding features.
 *
 * Responsibilities:
 *  - Display role-based menus
 *  - Handle login for Admins and other users
 *  - Delegate management operations to respective modules
 *  - Generate simple system reports
 *
 * Note: For demonstration purposes, the login process is simulated
 * without password validation or persistent storage.
 */
public class UCMS {

    // ANSI Color codes for terminal output
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String BLUE = "\u001B[34m";
    public static final String YELLOW = "\u001B[33m";
    public static final String ORANGE = "\u001B[38;5;208m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";
    public static final String BOLD = "\u001B[1m";
    public static final String DIM = "\u001B[2m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String BRIGHT_BLUE = "\u001B[94m";
    public static final String BRIGHT_CYAN = "\u001B[96m";

    /** Reference to the currently logged-in Admin object. */
    private static Admin admin;

    /**
     * Prints a colorful ASCII art banner for UCMS
     */
    private static void printBanner() {
        System.out.println();
        System.out.println(BRIGHT_CYAN + "╔═════════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + BOLD + BRIGHT_GREEN + "             ██╗   ██╗ ██████╗███╗   ███╗███████╗            " + BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + BOLD + BRIGHT_GREEN + "             ██║   ██║██╔════╝████╗ ████║██╔════╝            " + BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + BOLD + YELLOW + "             ██║   ██║██║     ██╔████╔██║███████╗            " + BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + BOLD + YELLOW + "             ██║   ██║██║     ██║╚██╔╝██║╚════██║            " + BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + BOLD + ORANGE + "             ╚██████╔╝╚██████╗██║ ╚═╝ ██║███████║            " + BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + BOLD + ORANGE + "              ╚═════╝  ╚═════╝╚═╝     ╚═╝╚══════╝            " + BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + CYAN + "                                                             " + BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + WHITE + "          " + BOLD + ">> UNIVERSITY COURSE MANAGEMENT SYSTEM <<" + RESET + WHITE + "          " + BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "╚═════════════════════════════════════════════════════════════╝" + RESET);
        System.out.println();
    }

    /**
     * Determines the user role (Admin, Lecturer, or Student)
     * and directs them to the appropriate menu interface.
     */
    public static void determineRole() {
        printBanner(); // Display the banner when starting the application
        String[] roles = {"Admin", "Lecturer", "Student", "Exit"};
        boolean running = true;

        while (running) {
            int choice = Utility.printMenu("Pick Your Role", roles);
            switch (choice) {
                case 1:
                    showAdminOptions();
                    break;
                case 2:
                    showLecturerOptions();
                    break;
                case 3:
                    showStudentOptions();
                    break;
                case 4:
                    System.out.println("Exiting UCMS. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid selection. Try again.");
                    break;
            }
        }
    }

    /**
     * Simulates admin login by prompting for first and last name.
     * In a real system, credentials would be validated against a database.
     *
     * @return true if login succeeds (always true in this demo)
     */
    public static boolean login() {
        Utility.printInputPromptMenu("Admin Login", 60);

        String adminFirstname = Utility.getValidName("Enter First Name: ");
        String adminLastname = Utility.getValidName("Enter Last Name: ");
        String adminEmail = Utility.getValidEmail("Enter Email Address: ");
        String adminPhoneNumber = Utility.getValidPhone("Enter Phone Number: ");
        String adminPassword = Utility.getNonEmptyString("Enter Password: ");

        // Create a new Admin object for the current session
        admin = new Admin(adminFirstname, adminLastname, adminEmail, adminPassword, "", adminPhoneNumber);
        
        System.out.println("✓ Login successful! Welcome, " + adminFirstname + " " + adminLastname);

        return true;
    }

    /**
     * Displays the Admin main menu and allows the user to perform
     * administrative operations such as managing courses, students,
     * lecturers, or generating reports.
     */
    public static void showAdminOptions() {
        String[] menuOptions = {"Manage Courses", "Manage Students", "Manage Lecturers", "Reports", "Exit"};

        // Perform simulated login (replace with actual authentication if implemented)
        boolean loggedIn = false;
        while (!loggedIn) {
            loggedIn = login();
        }

        int choice = Utility.printMenu("UCMS Admin Main Menu", menuOptions);

        switch (choice) {
            case 1:
                CourseManagementModule.courseManagement(admin);
                break;
            case 2:
                StudentManagementModule.manageStudents(admin);
                break;
            case 3:
                LecturerManagementModule.manageLecturers(admin);
                break;
            case 4:
                showReportOptions();
                break;
            case 5:
                System.exit(0);
        }
    }

    /**
     * Displays the Student main menu options.
     * Allows students to view modules, manage assessments, and view profile.
     */
    public static void showStudentOptions() {
        // Ask for Student ID to identify which student is logging in
        String studentId = Utility.getNonEmptyString("Enter your Student ID: ");
        
        // Find the student
        Student currentStudent = null;
        for (Student student : StudentManagementModule.studentsContainer) {
            if (student.getStudentId().equalsIgnoreCase(studentId)) {
                currentStudent = student;
                break;
            }
        }
        
        if (currentStudent == null) {
            System.out.println("✗ Student ID not found. Returning to main menu.");
            return;
        }
        
        System.out.println("✓ Welcome, " + currentStudent.getFirstname() + " " + currentStudent.getLastname() + "!\n");
        
        String[] menuOptions = {"View Modules", "View Profile", "View GPA", "Previous"};
        
        boolean running = true;
        while (running) {
            int choice = Utility.printMenu("UCMS Student Main Menu", menuOptions);
            
            switch (choice) {
                case 1:
                    System.out.println("\n--- Enrolled Modules ---");
                    if (currentStudent.getCourse() == null) {
                        System.out.println("You are not enrolled in any course yet.");
                    } else {
                        System.out.println("Course: " + currentStudent.getCourse().getCourseName());
                        System.out.println("Course Code: " + currentStudent.getCourse().getCourseCode());
                        if (currentStudent.getCourse().getModules() == null || currentStudent.getCourse().getModules().isEmpty()) {
                            System.out.println("No modules available for this course.");
                        } else {
                            System.out.println("\nModules:");
                            for (var module : currentStudent.getCourse().getModules()) {
                                System.out.println("  - " + module.getModuleName() + " (" + module.getModuleCode() + ")");
                            }
                        }
                    }
                    System.out.println("\nPress Enter to continue...");
                    Utility.waitForEnter();
                    break;
                case 2:
                    System.out.println("\n--- Student Profile ---");
                    try {
                        currentStudent.displayProfile();
                    } catch (Exception e) {
                        // Fallback if displayProfile throws exception (e.g., missing picture file)
                        System.out.println("Student ID: " + currentStudent.getStudentId());
                        System.out.println("Name: " + currentStudent.getFirstname() + " " + currentStudent.getLastname());
                        System.out.println("Email: " + currentStudent.getEmail());
                        System.out.println("Phone: " + currentStudent.getPhone());
                        System.out.println("Address: " + currentStudent.getAddress());
                        System.out.println("Date of Birth: " + currentStudent.getDateOfBirth());
                    }
                    System.out.println("\nPress Enter to continue...");
                    Utility.waitForEnter();
                    break;
                case 3:
                    System.out.println("\n--- Student GPA ---");
                    currentStudent.viewResults();
                    System.out.println("\nPress Enter to continue...");
                    Utility.waitForEnter();
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid selection. Try again.");
            }
        }
    }

    /**
     * Displays the Lecturer main menu options.
     * Allows lecturers to view modules, manage students, and view assignments.
     */
    public static void showLecturerOptions() {
        String[] menuOptions = {"View Assigned Modules", "View Students", "Manage Assessments", "Previous"};
        
        boolean running = true;
        while (running) {
            int choice = Utility.printMenu("UCMS Lecturer Main Menu", menuOptions);
            
            switch (choice) {
                case 1:
                    System.out.println("\n--- Assigned Modules ---");
                    System.out.println("Displaying modules assigned to you...");
                    // Note: This requires lecturer authentication and module assignment system
                    System.out.println("Feature requires lecturer login system to be implemented.");
                    System.out.println("Similar to Student authentication, Lecturer ID would be needed.");
                    System.out.println("\nPress Enter to continue...");
                    Utility.waitForEnter();
                    break;
                case 2:
                    System.out.println("\n--- All Students in System ---");
                    if (StudentManagementModule.studentsContainer.isEmpty()) {
                        System.out.println("No students found in the system.");
                    } else {
                        System.out.println("Total Students: " + StudentManagementModule.studentsContainer.size());
                        System.out.println();
                        for (Student student : StudentManagementModule.studentsContainer) {
                            System.out.println("Student ID: " + student.getStudentId());
                            System.out.println("Name: " + student.getFirstname() + " " + student.getLastname());
                            System.out.println("Email: " + student.getEmail());
                            System.out.println("Phone: " + student.getPhone());
                            System.out.println("Course Code: " + (student.getCourse() != null ? student.getCourse().getCourseCode() : "Not enrolled"));
                            System.out.println("---");
                        }
                    }
                    System.out.println("\nPress Enter to continue...");
                    Utility.waitForEnter();
                    break;
                case 3:
                    System.out.println("\n--- Manage Assessments ---");
                    System.out.println("Assessment management system...");
                    // Note: This requires assessment infrastructure to be implemented
                    System.out.println("Feature requires Assessment class and management system.");
                    System.out.println("Would allow creating, viewing, and grading assessments.");
                    System.out.println("\nPress Enter to continue...");
                    Utility.waitForEnter();
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid selection. Try again.");
            }
        }
    }

    /**
     * Displays reporting options and generates a simple system summary.
     * Currently uses static counts for demonstration purposes.
     */
    public static void showReportOptions() {
        String[] menuOptions = {"Generate Report", "Exit"};
        int choice = Utility.printMenu("Reports Menu", menuOptions);

        switch (choice) {
            case 1:
                Utility.printInputPromptMenu("SYSTEM REPORT", 60);

                // Get report parameters and generate report
                String[] reportData = getReportParameters();
                admin.generateReport(reportData);

                System.out.println("\nPress Enter to continue...");
                Utility.waitForEnter();

                // Return to Admin menu after generating report
                showAdminOptions();
                break;

            case 2:
                System.exit(0);
        }
    }

    /**
     * Collects and prepares the necessary parameters for generating a system report.
     * <p>
     * This method gathers key statistics such as the number of students, courses,
     * and lecturers in the system, and includes the name of the currently logged-in
     * admin. The returned array of strings is formatted to be passed directly to
     * the {@link Admin#generateReport(String[])} method.
     * </p>
     *
     * @return an array of strings containing, in order:
     *         <ol>
     *           <li>Number of courses</li>
     *           <li>Number of students</li>
     *           <li>Number of lecturers</li>
     *           <li>Admin full name (first + last)</li>
     *         </ol>
     */
    private static String[] getReportParameters() {

        // Get actual data from the management modules
        int numStudents = StudentManagementModule.studentsContainer.size();
        int numCourses = CourseManagement.CourseManagementModule.courseList.size();
        int numLecturers = LecturerManagementModule.lecturersList.size();

        // Construct and return a string array containing report parameters
        // This array matches the expected input for Admin's generateReport method inherited from the user class
        return new String[]{
                String.valueOf(numCourses),                 // Total number of courses
                String.valueOf(numStudents),                // Total number of students
                String.valueOf(numLecturers),               // Total number of lecturers
                admin.getFirstname() + " " + admin.getLastname()  // Admin full name
        };
    }

}
