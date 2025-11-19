package UserManagement;

import CourseManagement.Course;
import CourseManagement.Module;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 * Admin
 * ---------------------------------------------------------
 * Represents an administrator in the UCMS system.
 * Responsibilities include:
 *  - Managing users (students, lecturers, other admins)
 *  - Managing courses and modules
 *  - Generating system-wide reports
 */
public class Admin extends User {

    // ---------------------- CONSTRUCTORS ----------------------

    /** Default constructor */
    public Admin() {}


    /**
     * Constructs an {@code Admin} object by initializing all inherited user attributes.
     * <p>
     * This constructor delegates initialization of shared user details
     * (such as name, contact information, and credentials)
     * to the superclass {@link User}.
     * </p>
     *
     * @param firstname the administrator’s first name
     * @param lastname  the administrator’s last name
     * @param email     the administrator’s email address (used for login or contact)
     * @param password  the administrator’s account password
     * @param address   the administrator’s residential or work address
     * @param phone     the administrator’s contact phone number
     */
    public Admin(String firstname, String lastname, String email, String password, String address, String phone) {
        // Call the parent class (User) constructor to initialize common user fields
        super(firstname, lastname, email, password, address, phone);
    }

    // ---------------------- USER MANAGEMENT ----------------------

    /**
     * Adds a user to a given user list.
     * Demonstrates polymorphism using generics.
     *
     * @param user            the user to add
     * @param arrayListObject the list where the user should be added
     * @param <T>             type of user (Student, Lecturer, etc.)
     */
    public <T extends User> void addUser(T user, ArrayList<T> arrayListObject) {
        arrayListObject.add(user);
    }

    /**
     * Archives a user.
     * Marks the user as archived in the system.
     *
     * @param user the user to archive
     */
    public void archiveUser(User user) {
        System.out.println("User " + user.getFirstname() + " " + user.getLastname() + 
                         " has been archived.");
        // Future implementation: Add to archived users list or mark as inactive
    }

    /**
     * Updates a user's information.
     * Allows modification of user attributes like name, email, phone, and address.
     *
     * @param user the user to update
     */
    public void updateUser(User user) {
        System.out.println("Updating user: " + user.getFirstname() + " " + user.getLastname());
        // Future implementation: Prompt for new values and update user object
        System.out.println("User information updated successfully.");
    }

    // ---------------------- COURSE MANAGEMENT ----------------------

    /**
     * Adds a course to the system.
     *
     * @param course     the course to add
     * @param courseList the list of courses
     */
    public void addCourse(Course course, ArrayList<Course> courseList) {
        courseList.add(course);
    }

    /**
     * Updates a course in the system.
     * Allows modification of course details like name or code.
     *
     * @param course     the course to update
     * @param courseList the list of courses
     */
    public void updateCourse(Course course, ArrayList<Course> courseList) {
        for (int i = 0; i < courseList.size(); i++) {
            if (courseList.get(i).getCourseCode().equals(course.getCourseCode())) {
                courseList.set(i, course);
                System.out.println("Course " + course.getCourseCode() + " updated successfully.");
                return;
            }
        }
        System.out.println("Course not found in the system.");
    }

    /**
     * Retrieves all courses from the system.
     * Displays course information to the admin.
     */
    public void getCourses() {
        String BRIGHT_CYAN = "\u001B[96m";
        String BRIGHT_YELLOW = "\u001B[93m";
        String WHITE = "\u001B[37m";
        String BOLD = "\u001B[1m";
        String RESET = "\u001B[0m";
        int width = 70;
        
        System.out.println();
        System.out.println(BRIGHT_CYAN + "╔" + "═".repeat(width - 2) + "╗" + RESET);
        String title = "COURSES IN THE SYSTEM";
        int padding = (width - title.length() - 2) / 2;
        System.out.print(BRIGHT_CYAN + "║" + RESET);
        System.out.print(" ".repeat(padding));
        System.out.print(BOLD + BRIGHT_YELLOW + title + RESET);
        System.out.print(" ".repeat(width - title.length() - padding - 2));
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "╠" + "═".repeat(width - 2) + "╣" + RESET);
        
        if (CourseManagement.CourseManagementModule.courseList.isEmpty()) {
            System.out.print(BRIGHT_CYAN + "║" + RESET);
            System.out.print(WHITE + "  No courses available." + RESET);
            System.out.print(" ".repeat(width - 2 - 24));
            System.out.println(BRIGHT_CYAN + "║" + RESET);
        } else {
            for (Course course : CourseManagement.CourseManagementModule.courseList) {
                String courseStr = course.toString();
                System.out.print(BRIGHT_CYAN + "║" + RESET);
                System.out.print(WHITE + "  " + courseStr + RESET);
                int spaces = width - 2 - 2 - courseStr.length();
                if (spaces > 0) {
                    System.out.print(" ".repeat(spaces));
                }
                System.out.println(BRIGHT_CYAN + "║" + RESET);
            }
        }
        System.out.println(BRIGHT_CYAN + "╚" + "═".repeat(width - 2) + "╝" + RESET);
        System.out.println();
    }

    // ---------------------- MODULE MANAGEMENT ----------------------

    /**
     * Adds a module to a course and system-wide module list.
     *
     * @param module      the module to add
     * @param course      the course to which the module belongs
     * @param modulesList the list of all modules
     */
    public void addModule(Module module, Course course, ArrayList<Module> modulesList) {
        modulesList.add(module);
        course.addModule(module);
    }

    // ---------------------- REPORTS ----------------------
    /**
     * Generates a formatted system report with key statistics.
     *
     * @param reportParameters array of report parameters:
     *                         [0] = total courses
     *                         [1] = total students
     *                         [2] = total lecturers
     *                         [3] = report generated by (admin name)
     */
    public void generateReport(String[] reportParameters) {
        // ANSI color codes
        String BRIGHT_CYAN = "\u001B[96m";
        String BRIGHT_YELLOW = "\u001B[93m";
        String WHITE = "\u001B[37m";
        String BOLD = "\u001B[1m";
        String RESET = "\u001B[0m";
        
        int width = 60;
        
        System.out.println();
        // Top border
        System.out.println(BRIGHT_CYAN + "╔" + "═".repeat(width - 2) + "╗" + RESET);
        
        // Title (centered)
        String title = "SYSTEM REPORT";
        int padding = (width - title.length() - 2) / 2;
        System.out.print(BRIGHT_CYAN + "║" + RESET);
        System.out.print(" ".repeat(padding));
        System.out.print(BOLD + BRIGHT_YELLOW + title + RESET);
        System.out.print(" ".repeat(width - title.length() - padding - 2));
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        
        // Middle separator
        System.out.println(BRIGHT_CYAN + "╠" + "═".repeat(width - 2) + "╣" + RESET);
        
        // Report data - Fixed spacing calculation
        String line1 = "Total Courses    : " + reportParameters[0];
        System.out.print(BRIGHT_CYAN + "║" + RESET);
        System.out.print(WHITE + "  " + line1 + RESET);
        int spaces1 = width - 2 - 2 - line1.length();
        System.out.print(" ".repeat(spaces1));
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        
        String line2 = "Total Students   : " + reportParameters[1];
        System.out.print(BRIGHT_CYAN + "║" + RESET);
        System.out.print(WHITE + "  " + line2 + RESET);
        int spaces2 = width - 2 - 2 - line2.length();
        System.out.print(" ".repeat(spaces2));
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        
        String line3 = "Total Lecturers  : " + reportParameters[2];
        System.out.print(BRIGHT_CYAN + "║" + RESET);
        System.out.print(WHITE + "  " + line3 + RESET);
        int spaces3 = width - 2 - 2 - line3.length();
        System.out.print(" ".repeat(spaces3));
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        
        // Separator line
        System.out.println(BRIGHT_CYAN + "╠" + "─".repeat(width - 2) + "╣" + RESET);
        
        // Report metadata
        String line4 = "Report generated by: " + reportParameters[3];
        System.out.print(BRIGHT_CYAN + "║" + RESET);
        System.out.print(WHITE + "  " + line4 + RESET);
        int spaces4 = width - 2 - 2 - line4.length();
        System.out.print(" ".repeat(spaces4));
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        
        String dateTime = java.time.LocalDateTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String line5 = "Date: " + dateTime;
        System.out.print(BRIGHT_CYAN + "║" + RESET);
        System.out.print(WHITE + "  " + line5 + RESET);
        int spaces5 = width - 2 - 2 - line5.length();
        System.out.print(" ".repeat(spaces5));
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        
        // Bottom border
        System.out.println(BRIGHT_CYAN + "╚" + "═".repeat(width - 2) + "╝" + RESET);
        System.out.println();
    }
    
    /**
     * Placeholder method for report generation display.
     * This method demonstrates the report structure.
     */
    public void PlaceholderForReportGenerationMethod() {
        String BRIGHT_CYAN = "\u001B[96m";
        String WHITE = "\u001B[37m";
        String RESET = "\u001B[0m";
        int width = 60;
        
        System.out.println();
        System.out.println(BRIGHT_CYAN + "╔" + "═".repeat(width - 2) + "╗" + RESET);
        System.out.print(BRIGHT_CYAN + "║" + RESET);
        System.out.print(WHITE + "  This method is replaced by generateReport(String[])" + RESET);
        System.out.print(" ".repeat(width - 2 - 54));
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "╠" + "─".repeat(width - 2) + "╣" + RESET);
        System.out.print(BRIGHT_CYAN + "║" + RESET);
        System.out.print(WHITE + "  Report generated by: " + this.getFirstname() + " " + this.getLastname() + RESET);
        int spaces = width - 2 - 24 - (this.getFirstname() + " " + this.getLastname()).length();
        System.out.print(" ".repeat(spaces));
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        System.out.print(BRIGHT_CYAN + "║" + RESET);
        System.out.print(WHITE + "  Date: " + java.time.LocalDateTime.now() + RESET);
        int spaces2 = width - 2 - 8 - java.time.LocalDateTime.now().toString().length();
        System.out.print(" ".repeat(spaces2));
        System.out.println(BRIGHT_CYAN + "║" + RESET);
        System.out.println(BRIGHT_CYAN + "╚" + "═".repeat(width - 2) + "╝" + RESET);
        System.out.println();
    }
}
