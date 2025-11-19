import CourseManagement.*;
import UserManagement.*;
import Utilities.Utility;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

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
    public static final String BRIGHT_YELLOW = "\u001B[93m";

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
        // Perform simulated login (replace with actual authentication if implemented)
        boolean loggedIn = false;
        while (!loggedIn) {
            loggedIn = login();
        }

        // Keep admin logged in until they choose to logout
        boolean stayLoggedIn = true;
        while (stayLoggedIn) {
            String[] menuOptions = {"Manage Courses", "Manage Modules", "Manage Students", "Manage Lecturers", "Reports", "Logout"};
            int choice = Utility.printMenu("UCMS Admin Main Menu", menuOptions);

            switch (choice) {
                case 1:
                    CourseManagementModule.courseManagement(admin);
                    break;
                case 2:
                    manageModulesMenu(admin);
                    break;
                case 3:
                    StudentManagementModule.manageStudents(admin);
                    break;
                case 4:
                    LecturerManagementModule.manageLecturers(admin);
                    break;
                case 5:
                    showReportOptions();
                    break;
                case 6:
                    System.out.println(YELLOW + "\n✓ Logged out successfully. Returning to role selection..." + RESET);
                    admin = null; // Clear admin session
                    stayLoggedIn = false;
                    break;
                default:
                    System.out.println("Invalid selection. Try again.");
            }
        }
    }

    /**
     * Displays a menu to select a course and manage its modules.
     */
    private static void manageModulesMenu(Admin admin) {
        if (CourseManagementModule.courseList.isEmpty()) {
            System.out.println("\n" + YELLOW + "⚠ No courses available in the system." + RESET);
            System.out.println("Please create a course first from 'Manage Courses' menu.");
            System.out.println("\nPress Enter to continue...");
            Utility.waitForEnter();
            return;
        }

        // Display available courses
        System.out.println("\n" + BRIGHT_CYAN + "╔══════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(BRIGHT_CYAN + "║              SELECT COURSE TO MANAGE MODULES             ║" + RESET);
        System.out.println(BRIGHT_CYAN + "╠══════════════════════════════════════════════════════════╣" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        
        int index = 1;
        for (var course : CourseManagementModule.courseList) {
            String courseLine = "  " + index + ". " + course.getCourseCode() + " - " + course.getCourseName();
            int moduleCount = (course.getModules() != null) ? course.getModules().size() : 0;
            courseLine += " (" + moduleCount + " modules)";
            System.out.println(BRIGHT_CYAN + "║" + RESET + courseLine);
            index++;
        }
        
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + RESET + "  " + index + ". Back to Admin Menu");
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "╚══════════════════════════════════════════════════════════╝" + RESET);
        
        int choice = Utility.getValidMenuChoice(1, index);
        
        if (choice == index) {
            // Back option selected
            return;
        }
        
        // Get selected course
        Course selectedCourse = CourseManagementModule.courseList.get(choice - 1);
        
        // Display course info and manage modules
        CourseManagementModule.displayCourseInfo(selectedCourse);
        ModuleManagement.manageModules(admin, selectedCourse);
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
        String[] menuOptions = {"View All Modules", "View Students", "Manage Assessments", "Previous"};
        
        boolean running = true;
        while (running) {
            int choice = Utility.printMenu("UCMS Lecturer Main Menu", menuOptions);
            
            switch (choice) {
                case 1:
                    viewAllModules();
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
                    manageAssessments();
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
     * Displays all modules in the system grouped by course.
     */
    private static void viewAllModules() {
        System.out.println();
        System.out.println(BRIGHT_CYAN + "╔══════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(BRIGHT_CYAN + "║              ALL MODULES IN SYSTEM                       ║" + RESET);
        System.out.println(BRIGHT_CYAN + "╠══════════════════════════════════════════════════════════╣" + RESET);
        
        if (CourseManagementModule.courseList.isEmpty()) {
            System.out.println(BRIGHT_CYAN + "║" + RESET);
            System.out.println(BRIGHT_CYAN + "║" + RESET + "  " + YELLOW + "No courses found in the system." + RESET);
            System.out.println(BRIGHT_CYAN + "║" + RESET);
        } else {
            int totalModules = 0;
            boolean hasAnyModules = false;
            
            for (var course : CourseManagementModule.courseList) {
                if (course.getModules() != null && !course.getModules().isEmpty()) {
                    hasAnyModules = true;
                    System.out.println(BRIGHT_CYAN + "║" + RESET);
                    String courseHeader = "  Course: " + course.getCourseName() + " (" + course.getCourseCode() + ")";
                    System.out.println(BRIGHT_CYAN + "║" + RESET + " " + BRIGHT_YELLOW + courseHeader + RESET);
                    System.out.println(BRIGHT_CYAN + "║" + RESET + " " + BRIGHT_YELLOW + "═".repeat(courseHeader.length()) + RESET);
                    
                    for (var module : course.getModules()) {
                        totalModules++;
                        System.out.println(BRIGHT_CYAN + "║" + RESET);
                        System.out.println(BRIGHT_CYAN + "║" + RESET + "   " + BRIGHT_GREEN + "▸ " + RESET + BOLD + module.getModuleCode() + RESET + " - " + module.getModuleName());
                        System.out.println(BRIGHT_CYAN + "║" + RESET + "     Level: " + module.getLevel() + " | Semester: " + module.getSemester() + " | Credits: " + module.getCredits());
                        
                        if (module.getModuleLecturer() != null) {
                            System.out.println(BRIGHT_CYAN + "║" + RESET + "     Lecturer: " + module.getModuleLecturer().getFirstname() + " " + module.getModuleLecturer().getLastname());
                        } else {
                            System.out.println(BRIGHT_CYAN + "║" + RESET + "     Lecturer: " + DIM + "Not assigned" + RESET);
                        }
                    }
                }
            }
            
            if (!hasAnyModules) {
                System.out.println(BRIGHT_CYAN + "║" + RESET);
                System.out.println(BRIGHT_CYAN + "║" + RESET + "  " + YELLOW + "Courses exist but no modules have been added yet." + RESET);
                System.out.println(BRIGHT_CYAN + "║" + RESET);
            } else {
                System.out.println(BRIGHT_CYAN + "║" + RESET);
                System.out.println(BRIGHT_CYAN + "║" + RESET + " " + BRIGHT_GREEN + "Total Modules: " + totalModules + RESET);
            }
        }
        
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "╚══════════════════════════════════════════════════════════╝" + RESET);
        System.out.println("\nPress Enter to continue...");
        Utility.waitForEnter();
    }

    /**
     * Displays reporting options and generates a simple system summary.
     * Currently uses static counts for demonstration purposes.
     */
    public static void showReportOptions() {
        String[] menuOptions = {"Generate Report", "Back"};
        int choice = Utility.printMenu("Reports Menu", menuOptions);

        switch (choice) {
            case 1:
                Utility.printInputPromptMenu("SYSTEM REPORT", 60);

                // Get report parameters and generate report
                String[] reportData = getReportParameters();
                admin.generateReport(reportData);

                System.out.println("\nPress Enter to continue...");
                Utility.waitForEnter();
                break;

            case 2:
                // Return to Admin menu
                break;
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

    /**
     * Manages assessments - allows creating, viewing, and grading assessments.
     * This method provides a submenu for assessment operations.
     */
    private static void manageAssessments() {
        String[] menuOptions = {"Create New Assessment", "View All Assessments", 
                               "Grade Assessment", "View Assessment Statistics", "Previous"};
        
        boolean running = true;
        while (running) {
            int choice = Utility.printMenu("Assessment Management", menuOptions);
            
            switch (choice) {
                case 1:
                    createAssessment();
                    break;
                case 2:
                    viewAllAssessments();
                    break;
                case 3:
                    gradeAssessment();
                    break;
                case 4:
                    viewAssessmentStatistics();
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid selection. Try again.");
            }
        }
    }

    /**
     * Creates a new assessment in the system.
     */
    private static void createAssessment() {
        System.out.println("\n--- Create New Assessment ---");
        
        // Check if there are courses available
        if (CourseManagementModule.courseList.isEmpty()) {
            System.out.println(YELLOW + "⚠ No courses available in the system." + RESET);
            System.out.println("To create assessments, you need to:");
            System.out.println("  1. Login as Admin");
            System.out.println("  2. Go to Course Management");
            System.out.println("  3. Add a course");
            System.out.println("  4. Add modules to that course");
            System.out.println();
            System.out.println("Would you like to see a quick guide on setting up courses and modules?");
            boolean showGuide = Utility.getYesNoResponse("Show guide? (Y/N): ");
            
            if (showGuide) {
                displayCourseModuleGuide();
            }
            
            System.out.println("\nPress Enter to continue...");
            Utility.waitForEnter();
            return;
        }

        // Check if there are modules available in any course
        boolean hasModules = false;
        for (var course : CourseManagementModule.courseList) {
            if (course.getModules() != null && !course.getModules().isEmpty()) {
                hasModules = true;
                break;
            }
        }

        if (!hasModules) {
            System.out.println(YELLOW + "⚠ No modules available in any course." + RESET);
            System.out.println("Courses exist but have no modules yet.");
            System.out.println("To add modules:");
            System.out.println("  1. Login as Admin");
            System.out.println("  2. Go to Course Management → Update Course");
            System.out.println("  3. Select 'Manage Modules'");
            System.out.println("  4. Add modules to the course");
            System.out.println("\nPress Enter to continue...");
            Utility.waitForEnter();
            return;
        }

        // Get assessment details
        String assessmentId = Utility.getNonEmptyString("Enter Assessment ID (e.g., A001): ");
        
        // Check if ID already exists
        if (AssessmentManagement.findAssessmentById(assessmentId) != null) {
            System.out.println(RED + "✗ Assessment with ID " + assessmentId + " already exists!" + RESET);
            System.out.println("\nPress Enter to continue...");
            Utility.waitForEnter();
            return;
        }

        String title = Utility.getNonEmptyString("Enter Assessment Title: ");
        
        String[] typeOptions = {"Exam", "Assignment", "Quiz", "Project", "Lab"};
        int typeChoice = Utility.printMenu("Select Assessment Type", typeOptions);
        String type = typeOptions[typeChoice - 1];

        // Show available modules
        System.out.println("\n" + BRIGHT_CYAN + "╔══════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(BRIGHT_CYAN + "║              AVAILABLE MODULES                           ║" + RESET);
        System.out.println(BRIGHT_CYAN + "╠══════════════════════════════════════════════════════════╣" + RESET);
        
        int moduleCount = 0;
        for (var course : CourseManagementModule.courseList) {
            if (course.getModules() != null && !course.getModules().isEmpty()) {
                System.out.println(BRIGHT_CYAN + "║" + RESET);
                String courseHeader = "  Course: " + course.getCourseName() + " (" + course.getCourseCode() + ")";
                System.out.println(BRIGHT_CYAN + "║" + RESET + BRIGHT_YELLOW + courseHeader + RESET);
                
                for (var module : course.getModules()) {
                    moduleCount++;
                    String moduleInfo = "    • " + module.getModuleCode() + " - " + module.getModuleName();
                    System.out.println(BRIGHT_CYAN + "║" + RESET + "  " + moduleInfo);
                }
            }
        }
        
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "╚══════════════════════════════════════════════════════════╝" + RESET);
        System.out.println();

        String moduleCode = Utility.getNonEmptyString("Enter Module Code: ");
        CourseManagement.Module selectedModule = null;
        
        // Find the module
        for (var course : CourseManagementModule.courseList) {
            if (course.getModules() != null) {
                for (var module : course.getModules()) {
                    if (module.getModuleCode().equalsIgnoreCase(moduleCode)) {
                        selectedModule = module;
                        break;
                    }
                }
            }
            if (selectedModule != null) break;
        }

        if (selectedModule == null) {
            System.out.println(RED + "✗ Module not found!" + RESET);
            System.out.println("\nPress Enter to continue...");
            Utility.waitForEnter();
            return;
        }

        String dateStr = Utility.getNonEmptyString("Enter Date (YYYY-MM-DD): ");
        LocalDate date;
        try {
            date = LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (DateTimeParseException e) {
            System.out.println(YELLOW + "⚠ Invalid date format! Using today's date." + RESET);
            date = LocalDate.now();
        }

        double totalMarks = Utility.getValidDouble("Enter Total Marks: ", 1, 1000);

        // Create assessment
        Assessment assessment = new Assessment(assessmentId, title, type, selectedModule, date, totalMarks);
        AssessmentManagement.addAssessment(assessment);

        System.out.println();
        System.out.println(BRIGHT_GREEN + "╔══════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(BRIGHT_GREEN + "║          ✓ ASSESSMENT CREATED SUCCESSFULLY               ║" + RESET);
        System.out.println(BRIGHT_GREEN + "╠══════════════════════════════════════════════════════════╣" + RESET);
        System.out.println(BRIGHT_GREEN + "║" + RESET + " ID: " + assessmentId);
        System.out.println(BRIGHT_GREEN + "║" + RESET + " Title: " + title);
        System.out.println(BRIGHT_GREEN + "║" + RESET + " Type: " + type);
        System.out.println(BRIGHT_GREEN + "║" + RESET + " Module: " + selectedModule.getModuleCode() + " - " + selectedModule.getModuleName());
        System.out.println(BRIGHT_GREEN + "║" + RESET + " Date: " + date);
        System.out.println(BRIGHT_GREEN + "║" + RESET + " Total Marks: " + totalMarks);
        System.out.println(BRIGHT_GREEN + "╚══════════════════════════════════════════════════════════╝" + RESET);

        System.out.println("\nPress Enter to continue...");
        Utility.waitForEnter();
    }

    /**
     * Displays a guide on how to set up courses and modules.
     */
    private static void displayCourseModuleGuide() {
        System.out.println();
        System.out.println(BRIGHT_CYAN + "╔══════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(BRIGHT_CYAN + "║        COURSE & MODULE SETUP GUIDE                       ║" + RESET);
        System.out.println(BRIGHT_CYAN + "╠══════════════════════════════════════════════════════════╣" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + RESET + " " + BRIGHT_YELLOW + "Step 1: Add a Course" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Return to main menu");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Select 'Admin' role");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Choose 'Course Management'");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Select 'Add Course'");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Enter course name (e.g., Computer Science)");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Enter course code (e.g., CS)");
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + RESET + " " + BRIGHT_YELLOW + "Step 2: Add Modules to Course" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • From Course Management, choose 'Update Course'");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Enter the course code you just created");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Select 'Manage Modules'");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Choose 'Add Module'");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Enter module details:");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "     - Module Code (e.g., CS101)");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "     - Module Name (e.g., Introduction to Programming)");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "     - Level (e.g., 1, 2, 3)");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "     - Semester (e.g., 1, 2)");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "     - Credits (e.g., 15, 20, 30)");
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + RESET + " " + BRIGHT_YELLOW + "Step 3: Create Assessments" + RESET);
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Return to Lecturer menu");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Choose 'Manage Assessments'");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Select 'Create New Assessment'");
        System.out.println(BRIGHT_CYAN + "║" + RESET + "   • Now you can create assessments for the modules!");
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "╚══════════════════════════════════════════════════════════╝" + RESET);
        System.out.println();
    }

    /**
     * Views all assessments in the system.
     */
    private static void viewAllAssessments() {
        System.out.println("\n--- All Assessments ---");
        
        if (AssessmentManagement.assessmentsContainer.isEmpty()) {
            System.out.println("No assessments found in the system.");
        } else {
            System.out.println("Total Assessments: " + AssessmentManagement.assessmentsContainer.size());
            System.out.println();
            
            for (Assessment assessment : AssessmentManagement.assessmentsContainer) {
                System.out.println("Assessment ID: " + assessment.getAssessmentId());
                System.out.println("Title: " + assessment.getTitle());
                System.out.println("Type: " + assessment.getType());
                System.out.println("Module: " + assessment.getModule().getModuleCode() + " - " + 
                                 assessment.getModule().getModuleName());
                System.out.println("Date: " + assessment.getDate());
                System.out.println("Total Marks: " + assessment.getTotalMarks());
                System.out.println("Students Graded: " + assessment.getStudentGrades().size());
                System.out.println("---");
            }
        }

        System.out.println("\nPress Enter to continue...");
        Utility.waitForEnter();
    }

    /**
     * Grades a student's assessment.
     */
    private static void gradeAssessment() {
        System.out.println("\n--- Grade Assessment ---");
        
        if (AssessmentManagement.assessmentsContainer.isEmpty()) {
            System.out.println("No assessments available to grade.");
            System.out.println("\nPress Enter to continue...");
            Utility.waitForEnter();
            return;
        }

        if (StudentManagementModule.studentsContainer.isEmpty()) {
            System.out.println("No students in the system.");
            System.out.println("\nPress Enter to continue...");
            Utility.waitForEnter();
            return;
        }

        String assessmentId = Utility.getNonEmptyString("Enter Assessment ID: ");
        Assessment assessment = AssessmentManagement.findAssessmentById(assessmentId);

        if (assessment == null) {
            System.out.println(RED + "Assessment not found!" + RESET);
            System.out.println("\nPress Enter to continue...");
            Utility.waitForEnter();
            return;
        }

        System.out.println("\nAssessment: " + assessment.getTitle());
        System.out.println("Module: " + assessment.getModule().getModuleCode());
        System.out.println("Total Marks: " + assessment.getTotalMarks());

        String studentId = Utility.getNonEmptyString("\nEnter Student ID: ");
        
        // Verify student exists
        Student student = null;
        for (Student s : StudentManagementModule.studentsContainer) {
            if (s.getStudentId().equalsIgnoreCase(studentId)) {
                student = s;
                break;
            }
        }

        if (student == null) {
            System.out.println(RED + "Student not found!" + RESET);
            System.out.println("\nPress Enter to continue...");
            Utility.waitForEnter();
            return;
        }

        System.out.println("Student: " + student.getFirstname() + " " + student.getLastname());

        double marks = Utility.getValidDouble("Enter Marks (0-" + assessment.getTotalMarks() + "): ", 
                                             0, assessment.getTotalMarks());

        assessment.gradeStudent(studentId, marks);

        System.out.println(GREEN + "✓ Grade recorded successfully!" + RESET);
        System.out.println("Student: " + student.getFirstname() + " " + student.getLastname());
        System.out.println("Assessment: " + assessment.getTitle());
        System.out.println("Marks: " + marks + "/" + assessment.getTotalMarks());
        System.out.println("Percentage: " + String.format("%.2f%%", (marks / assessment.getTotalMarks()) * 100));

        System.out.println("\nPress Enter to continue...");
        Utility.waitForEnter();
    }

    /**
     * Views statistics for an assessment.
     */
    private static void viewAssessmentStatistics() {
        System.out.println("\n--- Assessment Statistics ---");
        
        if (AssessmentManagement.assessmentsContainer.isEmpty()) {
            System.out.println("No assessments available.");
            System.out.println("\nPress Enter to continue...");
            Utility.waitForEnter();
            return;
        }

        String assessmentId = Utility.getNonEmptyString("Enter Assessment ID: ");
        Assessment assessment = AssessmentManagement.findAssessmentById(assessmentId);

        if (assessment == null) {
            System.out.println(RED + "Assessment not found!" + RESET);
            System.out.println("\nPress Enter to continue...");
            Utility.waitForEnter();
            return;
        }

        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║           ASSESSMENT STATISTICS                          ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        
        int width = 60;
        
        // Assessment details
        String assessmentLine = " Assessment: " + assessment.getTitle();
        System.out.println("║" + assessmentLine + " ".repeat(width - 2 - assessmentLine.length()) + "║");
        
        String moduleLine = " Module: " + assessment.getModule().getModuleCode() + " - " + 
                           assessment.getModule().getModuleName();
        System.out.println("║" + moduleLine + " ".repeat(width - 2 - moduleLine.length()) + "║");
        
        String typeLine = " Type: " + assessment.getType();
        System.out.println("║" + typeLine + " ".repeat(width - 2 - typeLine.length()) + "║");
        
        String dateLine = " Date: " + assessment.getDate();
        System.out.println("║" + dateLine + " ".repeat(width - 2 - dateLine.length()) + "║");
        
        String marksLine = " Total Marks: " + assessment.getTotalMarks();
        System.out.println("║" + marksLine + " ".repeat(width - 2 - marksLine.length()) + "║");
        
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        
        // Statistics
        String gradedLine = " Students Graded: " + assessment.getStudentGrades().size();
        System.out.println("║" + gradedLine + " ".repeat(width - 2 - gradedLine.length()) + "║");
        
        if (!assessment.getStudentGrades().isEmpty()) {
            String avgScoreLine = " Average Score: " + String.format("%.2f", assessment.calculateAverage()) + 
                                "/" + assessment.getTotalMarks();
            System.out.println("║" + avgScoreLine + " ".repeat(width - 2 - avgScoreLine.length()) + "║");
            
            String avgPctLine = " Average Percentage: " + 
                              String.format("%.2f%%", (assessment.calculateAverage() / assessment.getTotalMarks()) * 100);
            System.out.println("║" + avgPctLine + " ".repeat(width - 2 - avgPctLine.length()) + "║");
            
            String passRateLine = " Pass Rate (≥50%): " + String.format("%.2f%%", assessment.calculatePassRate());
            System.out.println("║" + passRateLine + " ".repeat(width - 2 - passRateLine.length()) + "║");
        } else {
            String noGradesLine = " No grades recorded yet.";
            System.out.println("║" + noGradesLine + " ".repeat(width - 2 - noGradesLine.length()) + "║");
        }
        
        System.out.println("╚══════════════════════════════════════════════════════════╝");

        System.out.println("\nPress Enter to continue...");
        Utility.waitForEnter();
    }

}
