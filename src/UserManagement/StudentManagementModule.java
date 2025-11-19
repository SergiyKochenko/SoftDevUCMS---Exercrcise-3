package UserManagement;

import CourseManagement.Course;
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

        String[] menuOptions = {"Add Students", "Show Students","Show Students (sorted)", "Search Student", "Remove Students", "Update Student", "Previous"};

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
                updateStudent();      // Update student information
                break;
            case 7:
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

        // Prompt for the number of students to add with validation
        int studentCount = Utility.getValidInt("How many students would you like to add?: ", 1, 100);

        // Loop to collect details for each student
        for (int i = 1; i <= studentCount; i++) {

            System.out.println("\n--- Student " + i + " of " + studentCount + " ---");
            
            // Generate a unique student ID
            String studentID = "S00" + Student.getStudentCount();

            // Get validated inputs
            String firstname = Utility.getValidName("Enter Firstname: ");
            String lastname = Utility.getValidName("Enter Lastname: ");
            String dateOfBirth = Utility.getValidDate("Enter Date of Birth (YYYY-MM-DD): ");
            String address = Utility.getNonEmptyString("Enter Address: ");
            String phone = Utility.getValidPhone("Enter Phone number: ");
            String email = Utility.getValidEmail("Enter Email Address: ");
            String course = Utility.getNonEmptyString("Enter Course Code: ");

            try {
                // Create new Student object
                Student newStudent = new Student(
                        firstname, lastname, email,
                        "", address, phone,
                        studentID, dateOfBirth
                );

                // Add student to container via admin's addUser method
                admin.addUser(newStudent, studentsContainer);
                System.out.println("✓ Student " + firstname + " " + lastname + " (" + studentID + ") added successfully!");

            } catch (IllegalArgumentException e) {
                // Handle invalid input and allow re-entry
                System.out.println("Error: " + e.getMessage());
                i--; // Retry this student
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
     * Prompts admin for student ID and removes the matching student.
     */
    public static void removeStudents() {
        Utility.printInputPromptMenu("Remove Student", 60);
        
        if (studentsContainer.isEmpty()) {
            System.out.println("No students to remove.");
            return;
        }
        
        String studentId = Utility.getNonEmptyString("Enter Student ID: ");
        
        boolean removed = false;
        for (int i = 0; i < studentsContainer.size(); i++) {
            if (studentsContainer.get(i).getStudentId().equalsIgnoreCase(studentId)) {
                Student removedStudent = studentsContainer.remove(i);
                System.out.println("✓ Successfully removed: " + removedStudent.getFirstname() + " " + 
                                 removedStudent.getLastname() + " (" + studentId + ")");
                removed = true;
                break;
            }
        }
        
        if (!removed) {
            System.out.println("✗ Student with ID " + studentId + " not found.");
        }
        
        System.out.println("==========================================================");
    }

    /**
     * Updates student information in the system.
     * Allows the admin to select and update student attributes such as name, address, or contact info.
     */
    public static void updateStudent() {
        Utility.printInputPromptMenu("Update Student", 60);
        
        if (studentsContainer.isEmpty()) {
            System.out.println("No students to update.");
            return;
        }
        
        String studentId = Utility.getNonEmptyString("Enter Student ID: ");
        
        Student studentToUpdate = null;
        for (Student student : studentsContainer) {
            if (student.getStudentId().equalsIgnoreCase(studentId)) {
                studentToUpdate = student;
                break;
            }
        }
        
        if (studentToUpdate == null) {
            System.out.println("✗ Student with ID " + studentId + " not found.");
            return;
        }
        
        System.out.println("\nCurrent student information:");
        System.out.println(studentToUpdate);
        System.out.println("Email: " + studentToUpdate.getEmail());
        System.out.println("Phone: " + studentToUpdate.getPhone());
        System.out.println("Address: " + studentToUpdate.getAddress());
        System.out.println("Date of Birth: " + studentToUpdate.getDateOfBirth());
        
        String[] updateOptions = {"Update First Name", "Update Last Name", "Update Email", 
                                 "Update Phone", "Update Address", "Update Date of Birth", "Cancel"};
        int choice = Utility.printMenu("Update Student", updateOptions);
        
        switch (choice) {
            case 1:
                String newFirstname = Utility.getValidName("Enter new first name: ");
                studentToUpdate.setFirstname(newFirstname);
                System.out.println("✓ First name updated successfully.");
                break;
            case 2:
                String newLastname = Utility.getValidName("Enter new last name: ");
                studentToUpdate.setLastname(newLastname);
                System.out.println("✓ Last name updated successfully.");
                break;
            case 3:
                String newEmail = Utility.getValidEmail("Enter new email: ");
                studentToUpdate.setEmail(newEmail);
                System.out.println("✓ Email updated successfully.");
                break;
            case 4:
                String newPhone = Utility.getValidPhone("Enter new phone: ");
                studentToUpdate.setPhone(newPhone);
                System.out.println("✓ Phone updated successfully.");
                break;
            case 5:
                String newAddress = Utility.getNonEmptyString("Enter new address: ");
                studentToUpdate.setAddress(newAddress);
                System.out.println("✓ Address updated successfully.");
                break;
            case 6:
                String newDob = Utility.getValidDate("Enter new date of birth (YYYY-MM-DD): ");
                studentToUpdate.setDateOfBirth(newDob);
                System.out.println("✓ Date of birth updated successfully.");
                break;
            case 7:
                System.out.println("Update cancelled.");
                return;
            default:
                System.out.println("Invalid choice.");
        }
        
        System.out.println("==========================================================");
    }


    // --------------------------- Implement search function here ---------------------------

    /**
     * Searches for a student in the system by student ID or name.
     * Allows the admin to search for students using either their unique student ID
     * or their first/last name (partial match supported).
     */
    public static void searchStudent() {
        Utility.printInputPromptMenu("Search Student", 60);

        String[] searchOptions = {"Student ID", "Name"};
        int searchChoice = Utility.printMenu("Search by", searchOptions);

        boolean found = false;

        switch (searchChoice) {
            case 1:
                // Search by Student ID
                String searchId = Utility.getNonEmptyString("Enter Student ID: ");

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
                String searchName = Utility.getNonEmptyString("Enter Student Name (first or last): ").toLowerCase();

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
