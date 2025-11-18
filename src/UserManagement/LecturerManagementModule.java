package UserManagement;

import java.util.ArrayList;
import java.util.Scanner;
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
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("How many lecturers would you like to add?: ");
        int lecturerCount = scanner.nextInt();
        scanner.nextLine();
        
        for (int i = 1; i <= lecturerCount; i++) {
            String lecturerId = "L00" + Lecturer.getLecturerCount();
            
            System.out.print("Enter First Name: ");
            String firstname = scanner.nextLine();
            
            System.out.print("Enter Last Name: ");
            String lastname = scanner.nextLine();
            
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();
            
            System.out.print("Enter Phone: ");
            String phone = scanner.nextLine();
            
            System.out.print("Enter Address: ");
            String address = scanner.nextLine();
            
            System.out.print("Enter Department: ");
            String department = scanner.nextLine();
            
            Lecturer newLecturer = new Lecturer(firstname, lastname, email, "", 
                                               address, phone, lecturerId, department);
            
            admin.addUser(newLecturer, lecturersList);
            System.out.println("Lecturer " + firstname + " " + lastname + " added successfully.");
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
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Search by:");
        System.out.println("1. Lecturer ID");
        System.out.println("2. Name");
        System.out.print("Enter your choice: ");
        int searchChoice = scanner.nextInt();
        scanner.nextLine();
        
        boolean found = false;
        
        switch (searchChoice) {
            case 1:
                System.out.print("Enter Lecturer ID: ");
                String searchId = scanner.nextLine();
                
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
                System.out.print("Enter Lecturer Name: ");
                String searchName = scanner.nextLine().toLowerCase();
                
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
        Scanner scanner = new Scanner(System.in);
        
        if (lecturersList.isEmpty()) {
            System.out.println("No lecturers to remove.");
            return;
        }
        
        System.out.print("Enter Lecturer ID: ");
        String lecturerId = scanner.nextLine();
        
        boolean removed = false;
        for (int i = 0; i < lecturersList.size(); i++) {
            if (lecturersList.get(i).getLecturerId().equalsIgnoreCase(lecturerId)) {
                Lecturer removedLecturer = lecturersList.remove(i);
                System.out.println("Successfully removed: " + removedLecturer.getFirstname() + " " +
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
        Scanner scanner = new Scanner(System.in);
        
        if (lecturersList.isEmpty()) {
            System.out.println("No lecturers to update.");
            return;
        }
        
        System.out.print("Enter Lecturer ID: ");
        String lecturerId = scanner.nextLine();
        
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
                System.out.print("Enter new first name: ");
                String newFirstname = scanner.nextLine();
                lecturerToUpdate.setFirstname(newFirstname);
                System.out.println("First name updated successfully.");
                break;
            case 2:
                System.out.print("Enter new last name: ");
                String newLastname = scanner.nextLine();
                lecturerToUpdate.setLastname(newLastname);
                System.out.println("Last name updated successfully.");
                break;
            case 3:
                System.out.print("Enter new email: ");
                String newEmail = scanner.nextLine();
                lecturerToUpdate.setEmail(newEmail);
                System.out.println("Email updated successfully.");
                break;
            case 4:
                System.out.print("Enter new phone: ");
                String newPhone = scanner.nextLine();
                lecturerToUpdate.setPhone(newPhone);
                System.out.println("Phone updated successfully.");
                break;
            case 5:
                System.out.print("Enter new address: ");
                String newAddress = scanner.nextLine();
                lecturerToUpdate.setAddress(newAddress);
                System.out.println("Address updated successfully.");
                break;
            case 6:
                System.out.print("Enter new department: ");
                String newDepartment = scanner.nextLine();
                lecturerToUpdate.setDepartment(newDepartment);
                System.out.println("Department updated successfully.");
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
