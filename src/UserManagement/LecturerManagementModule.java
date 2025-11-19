package UserManagement;

import java.util.ArrayList;
import Utilities.Utility;

/**
 * LecturerManagementModule
 * ---------------------------------------------------------
 * Provides methods to manage lecturers within the UCMS system.
 * Responsibilities include:
 *  - Maintaining a list of all lecturers.
 *  - Providing a menu interface for Admins to manage lecturers.
 *  - Adding, updating, removing, and displaying lecturers.
 */
public class LecturerManagementModule {

    /** Container to store all Lecturer objects in the system */
    public static ArrayList<Lecturer> lecturersList = new ArrayList<>();

    /**
     * Entry point for managing lecturers.
     * Displays a menu for admin actions (add, show, remove, update lecturers).
     *
     * @param admin the Admin object performing lecturer management
     */
    public static void manageLecturers(Admin admin) {
        String[] menuOptions = {"Add Lecturer", "Show Lecturers", "Search Lecturer", 
                               "Remove Lecturer", "Update Lecturer", "Previous"};
        
        int choice = Utility.printMenu("Lecturer Management", menuOptions);
        
        switch (choice) {
            case 1:
                addLecturer(admin);
                break;
            case 2:
                showLecturers();
                break;
            case 3:
                searchLecturer();
                break;
            case 4:
                removeLecturer();
                break;
            case 5:
                updateLecturer();
                break;
            case 6:
                return;
            default:
                System.out.println("Invalid selection. Please try again.");
                manageLecturers(admin);
        }
    }
    
    /**
     * Adds one or more lecturers to the system.
     */
    public static void addLecturer(Admin admin) {
        Utility.printInputPromptMenu("Add Lecturer", 60);
        
        // Validate lecturer count
        int lecturerCount = Utility.getValidInt("How many lecturers would you like to add? (1-50): ", 1, 50);
        
        for (int i = 1; i <= lecturerCount; i++) {
            System.out.println("\n--- Adding Lecturer " + i + " of " + lecturerCount + " ---");
            
            String lecturerId = "L00" + Lecturer.getLecturerCount();
            
            // Validate all inputs
            String firstname = Utility.getValidName("Enter First Name: ");
            String lastname = Utility.getValidName("Enter Last Name: ");
            String email = Utility.getValidEmail("Enter Email: ");
            String phone = Utility.getValidPhone("Enter Phone: ");
            String address = Utility.getNonEmptyString("Enter Address: ");
            String department = Utility.getNonEmptyString("Enter Department: ");
            
            Lecturer newLecturer = new Lecturer(firstname, lastname, email, "", 
                                               address, phone, lecturerId, department);
            
            admin.addUser(newLecturer, lecturersList);
            System.out.println("✓ Lecturer " + firstname + " " + lastname + " added successfully with ID: " + lecturerId);
            System.out.println("===================================================");
        }
        
        manageLecturers(admin);
    }
    
    /**
     * Displays all lecturers in the system.
     */
    public static void showLecturers() {
        System.out.println("=====================  Lecturers in the System =====================");
        if (lecturersList.isEmpty()) {
            System.out.println("No lecturers to display.");
        } else {
            for (Lecturer lecturer : lecturersList) {
                System.out.println(lecturer);
                System.out.println("Department: " + lecturer.getDepartment());
                System.out.println("Modules Taught: " + lecturer.getModulesTaught().size());
                System.out.println("---------------------------------------------------");
            }
        }
    }
    
    /**
     * Searches for a lecturer by ID or name.
     */
    public static void searchLecturer() {
        Utility.printInputPromptMenu("Search Lecturer", 60);
        
        String[] searchOptions = {"Lecturer ID", "Name"};
        int searchChoice = Utility.printMenu("Search by", searchOptions);
        
        boolean found = false;
        
        switch (searchChoice) {
            case 1:
                String searchId = Utility.getNonEmptyString("Enter Lecturer ID: ");
                
                for (Lecturer lecturer : lecturersList) {
                    if (lecturer.getLecturerId().equalsIgnoreCase(searchId)) {
                        System.out.println("===================== Lecturer Found =====================");
                        System.out.println(lecturer);
                        System.out.println("Email: " + lecturer.getEmail());
                        System.out.println("Phone: " + lecturer.getPhone());
                        System.out.println("Department: " + lecturer.getDepartment());
                        found = true;
                        break;
                    }
                }
                break;
                
            case 2:
                String searchName = Utility.getNonEmptyString("Enter Lecturer Name (first or last): ").toLowerCase();
                
                System.out.println("===================== Search Results =====================");
                for (Lecturer lecturer : lecturersList) {
                    String fullName = (lecturer.getFirstname() + " " + lecturer.getLastname()).toLowerCase();
                    if (fullName.contains(searchName) ||
                        lecturer.getFirstname().toLowerCase().contains(searchName) ||
                        lecturer.getLastname().toLowerCase().contains(searchName)) {
                        System.out.println(lecturer);
                        found = true;
                    }
                }
                break;
                
            default:
                System.out.println("Invalid choice.");
                return;
        }
        
        if (!found) {
            System.out.println("No lecturer found matching the search criteria.");
        }
        
        System.out.println("==========================================================");
    }
    
    /**
     * Removes a lecturer from the system.
     */
    public static void removeLecturer() {
        Utility.printInputPromptMenu("Remove Lecturer", 60);
        
        if (lecturersList.isEmpty()) {
            System.out.println("No lecturers to remove.");
            return;
        }
        
        String lecturerId = Utility.getNonEmptyString("Enter Lecturer ID: ");
        
        boolean removed = false;
        for (int i = 0; i < lecturersList.size(); i++) {
            if (lecturersList.get(i).getLecturerId().equalsIgnoreCase(lecturerId)) {
                Lecturer removedLecturer = lecturersList.remove(i);
                System.out.println("✓ Successfully removed: " + removedLecturer.getFirstname() + " " +
                                 removedLecturer.getLastname() + " (" + lecturerId + ")");
                removed = true;
                break;
            }
        }
        
        if (!removed) {
            System.out.println("Lecturer with ID " + lecturerId + " not found.");
        }
        
        System.out.println("==========================================================");
    }
    
    /**
     * Updates lecturer information.
     */
    public static void updateLecturer() {
        Utility.printInputPromptMenu("Update Lecturer", 60);
        
        if (lecturersList.isEmpty()) {
            System.out.println("No lecturers to update.");
            return;
        }
        
        String lecturerId = Utility.getNonEmptyString("Enter Lecturer ID: ");
        
        Lecturer lecturerToUpdate = null;
        for (Lecturer lecturer : lecturersList) {
            if (lecturer.getLecturerId().equalsIgnoreCase(lecturerId)) {
                lecturerToUpdate = lecturer;
                break;
            }
        }
        
        if (lecturerToUpdate == null) {
            System.out.println("Lecturer with ID " + lecturerId + " not found.");
            return;
        }
        
        System.out.println("Current lecturer information:");
        System.out.println(lecturerToUpdate);
        
        String[] updateOptions = {"Update First Name", "Update Last Name", "Update Email",
                                 "Update Phone", "Update Address", "Update Department", "Cancel"};
        int choice = Utility.printMenu("Update Lecturer", updateOptions);
        
        switch (choice) {
            case 1:
                String newFirstname = Utility.getValidName("Enter new first name: ");
                lecturerToUpdate.setFirstname(newFirstname);
                System.out.println("✓ First name updated successfully.");
                break;
            case 2:
                String newLastname = Utility.getValidName("Enter new last name: ");
                lecturerToUpdate.setLastname(newLastname);
                System.out.println("✓ Last name updated successfully.");
                break;
            case 3:
                String newEmail = Utility.getValidEmail("Enter new email: ");
                lecturerToUpdate.setEmail(newEmail);
                System.out.println("✓ Email updated successfully.");
                break;
            case 4:
                String newPhone = Utility.getValidPhone("Enter new phone: ");
                lecturerToUpdate.setPhone(newPhone);
                System.out.println("✓ Phone updated successfully.");
                break;
            case 5:
                String newAddress = Utility.getNonEmptyString("Enter new address: ");
                lecturerToUpdate.setAddress(newAddress);
                System.out.println("✓ Address updated successfully.");
                break;
            case 6:
                String newDepartment = Utility.getNonEmptyString("Enter new department: ");
                lecturerToUpdate.setDepartment(newDepartment);
                System.out.println("✓ Department updated successfully.");
                break;
            case 7:
                System.out.println("Update cancelled.");
                return;
            default:
                System.out.println("Invalid choice.");
        }
        
        System.out.println("==========================================================");
    }
}
