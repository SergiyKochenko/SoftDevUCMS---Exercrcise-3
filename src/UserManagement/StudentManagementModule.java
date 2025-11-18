package UserManagement;

import CourseManagement.Course;
import java.util.Scanner;
import Utilities.Utility;

/**
 * StudentManagementModule
 * ---------------------------------------------------------
 * Provides methods to manage students within the UCMS system.
 * This includes adding new students, showing all students,
 * removing students, and updating student information.
 *
 * Responsibilities:
 *  - Maintain a list of all students in the system.
 *  - Provide a menu interface for Admins to manage students.
 *  - Validate student input and handle exceptions.
 */
import java.util.ArrayList;
public class StudentManagementModule {
    /** Container to store all student objects in the system. */
    /*
    * Data structure changed to ArrayList due to the following reasons:
    * 1. Dynamic sizing - ArrayList grows automatically as students are added without pre-defining capacity
    * 2. Fast access - Provides O(1) time complexity for accessing students by index
    * 3. Flexibility - Easy to add, remove, and iterate through student objects
    * 4. Built-in methods - Offers convenient methods like contains(), remove(), size() for student management
    * 5. Sorting support - Can be easily sorted using Collections.sort() for displaying sorted student lists
    * */
    public static ArrayList<Student> studentsContainer = new ArrayList<>();

    /**
     * Displays the main student management menu and routes the admin
     * to the selected student operation.
     *
     * @param admin the Admin object performing management operations
     */
    public static void manageStudents(Admin admin) {

        String[] menuOptions = {"Add Students", "Show Students","Show Students (sorted)", "Search Student", "Remove Students", "Previous"};

        int choice = Utility.printMenu("Student Management", menuOptions);

        switch (choice) {
            case 1:
                addStudents(admin);   // Add new student(s)
                break;
            case 2:
                showStudents();       // Display all students
                break;
            case 3:
                showStudentsSorted(); // Display students sorted by name
                break;
            case 4:
                searchStudent();      // Search for a student
                break;
            case 5:
                removeStudents();     // Remove a student by ID
                break;
            case 6:
                return;               // Return to previous menu
            default:
                System.out.println("Invalid selection. Please try again.");
                manageStudents(admin);
        }
    }

    /**
     * Adds one or more students to the system.
     * Prompts the admin for student details, creates Student objects,
     * and stores them in the studentsContainer list.
     *
     * @param admin the Admin object responsible for adding students
     */
    public static void addStudents(Admin admin) {
        Utility.printInputPromptMenu("Add Students", 60);

        Scanner scanner = new Scanner(System.in);

        // Prompt for the number of students to add
        System.out.print("How many students would you like to add?: ");
        int studentCount = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline

        // Loop to collect details for each student
        for (int i = 1; i <= studentCount; i++) {

            // Generate a unique student ID
            String studentID = "S00" + Student.getStudentCount();

            System.out.print("Enter Firstname: ");
            String firstname = scanner.nextLine();

            System.out.print("Enter Lastname: ");
            String lastname = scanner.nextLine();

            System.out.print("Enter Date of Birth: ");
            String dateOfBirth = scanner.nextLine();

            System.out.print("Enter Address: ");
            String address = scanner.nextLine();

            System.out.print("Enter Phone number: ");
            String phone = scanner.nextLine();

            System.out.print("Enter Email Address: ");
            String email = scanner.nextLine();

            System.out.print("Enter Course Code: ");
            String course = scanner.nextLine();

            try {
                // Create new Student object
                Student newStudent = new Student(
                        firstname, lastname, email,
                        "", address, phone,
                        studentID, dateOfBirth
                );

                // Add student to container via admin's addUser method
                studentsContainer.add(newStudent);
                studentsContainer.remove(newStudent);
                boolean isFound = studentsContainer.contains(newStudent);

                admin.addUser(newStudent, studentsContainer);

            } catch (IllegalArgumentException e) {
                // Handle invalid input and allow re-entry
                System.out.println(e.getMessage());
                addStudents(admin);
            }

            System.out.println("===================================================");
        }
    }

    /**
     * Displays all students currently stored in the system.
     * Iterates over the studentsContainer and prints each student object.
     */
    public static void showStudents() {
        System.out.println("=====================  Students in the System =====================");
        if (studentsContainer.isEmpty()) {
            System.out.println("Nothing to show");
        } else {
            for (Student student : studentsContainer) {
                System.out.println(student); // Assumes Student.toString() is overridden
            }
        }
    }

    /**
     * Removes a student from the system based on their unique student ID.
     * Currently a placeholder method; implementation should validate input
     * and remove the corresponding student from studentsContainer.
     */
    public static void removeStudents() {
        System.out.print("Enter Student ID: ");
        // TODO: Implement actual removal logic
    }

    /**
     * Updates student information in the system.
     * Currently a placeholder method; implementation should allow the admin
     * to select and update student attributes such as name, address, or course.
     */
    public static void updateStudent() {
        System.out.print("How many students would you like to remove?: ");
        // TODO: Implement update logic
    }


    // --------------------------- Implement search function here ---------------------------

    /**
     * Searches for a student in the system by student ID or name.
     * Allows the admin to search for students using either their unique student ID
     * or their first/last name (partial match supported).
     */
    public static void searchStudent() {
        Utility.printInputPromptMenu("Search Student", 60);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Search by:");
        System.out.println("1. Student ID");
        System.out.println("2. Name");
        System.out.print("Enter your choice: ");
        int searchChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        boolean found = false;

        switch (searchChoice) {
            case 1:
                // Search by Student ID
                System.out.print("Enter Student ID: ");
                String searchId = scanner.nextLine();

                for (Student student : studentsContainer) {
                    if (student.getStudentId().equalsIgnoreCase(searchId)) {
                        System.out.println("===================== Student Found =====================");
                        System.out.println(student);
                        System.out.println("Email: " + student.getEmail());
                        System.out.println("Phone: " + student.getPhone());
                        System.out.println("Address: " + student.getAddress());
                        System.out.println("Date of Birth: " + student.getDateOfBirth());
                        found = true;
                        break;
                    }
                }
                break;

            case 2:
                // Search by Name (first or last name)
                System.out.print("Enter Student Name (first or last): ");
                String searchName = scanner.nextLine().toLowerCase();

                System.out.println("===================== Search Results =====================");
                for (Student student : studentsContainer) {
                    String fullName = (student.getFirstname() + " " + student.getLastname()).toLowerCase();
                    if (fullName.contains(searchName) || 
                        student.getFirstname().toLowerCase().contains(searchName) ||
                        student.getLastname().toLowerCase().contains(searchName)) {
                        System.out.println(student);
                        found = true;
                    }
                }
                break;

            default:
                System.out.println("Invalid choice.");
                return;
        }

        if (!found) {
            System.out.println("No student found matching the search criteria.");
        }

        System.out.println("==========================================================");
    }

    // --------------------------- End of Search Function Logic -----------------------------


    // --------------------------- Implement Sorting function here -------------------------

    /**
     * Displays all students in the system sorted by their first name in ascending order.
     * Uses a simple bubble sort algorithm to sort the students alphabetically.
     */
    public static void showStudentsSorted() {
        System.out.println("===================== Students (Sorted by Name) =====================");
        
        if (studentsContainer.isEmpty()) {
            System.out.println("Nothing to show");
            return;
        }

        // Create a copy of the list to avoid modifying the original order
        ArrayList<Student> sortedStudents = new ArrayList<>(studentsContainer);

        // Bubble sort by first name
        for (int i = 0; i < sortedStudents.size() - 1; i++) {
            for (int j = 0; j < sortedStudents.size() - i - 1; j++) {
                String name1 = sortedStudents.get(j).getFirstname().toLowerCase();
                String name2 = sortedStudents.get(j + 1).getFirstname().toLowerCase();
                
                if (name1.compareTo(name2) > 0) {
                    // Swap students
                    Student temp = sortedStudents.get(j);
                    sortedStudents.set(j, sortedStudents.get(j + 1));
                    sortedStudents.set(j + 1, temp);
                }
            }
        }

        // Display sorted students
        for (Student student : sortedStudents) {
            System.out.println(student);
        }
        
        System.out.println("======================================================================");
    }

    // --------------------------- End of Sorting Function Logic -----------------------------
}
