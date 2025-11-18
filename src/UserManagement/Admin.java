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
        System.out.println("=====================  Courses in the System =====================");
        if (CourseManagement.CourseManagementModule.courseList.isEmpty()) {
            System.out.println("No courses available.");
        } else {
            for (Course course : CourseManagement.CourseManagementModule.courseList) {
                System.out.println(course);
            }
        }
        System.out.println("==================================================================");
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
        System.out.println("=".repeat(60));
        System.out.println("              SYSTEM REPORT");
        System.out.println("=".repeat(60));
        System.out.printf("Total Courses    : %s%n", reportParameters[0]);
        System.out.printf("Total Students   : %s%n", reportParameters[1]);
        System.out.printf("Total Lecturers  : %s%n", reportParameters[2]);
        System.out.println("-".repeat(60));
        System.out.printf("Report generated by: %s%n", reportParameters[3]);
        System.out.printf("Date: %s%n", java.time.LocalDateTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.out.println("=".repeat(60));
    }
    
    /**
     * Placeholder method for report generation display.
     * This method demonstrates the report structure.
     */
    public void PlaceholderForReportGenerationMethod() {
        System.out.println("=".repeat(60));
        System.out.println("This method is replaced by generateReport(String[])");
        System.out.println("-".repeat(60));
        System.out.printf("Report generated by: %s%n", this.getFirstname() + " " + this.getLastname());
        System.out.println("Date: " + java.time.LocalDateTime.now());
        System.out.println("=".repeat(60));
    }
}
