package CourseManagement;

import Interfaces.Assignable;
import UserManagement.Lecturer;
import UserManagement.User;

import java.io.File;

/**
 * Module
 * ---------------------------------------------------------
 * Represents an academic module within a course in the UCMS system.
 * Responsibilities include:
 *  - Storing module details: code, name, level, semester, credits
 *  - Managing module outline files
 *  - Assigning the module to a Lecturer (or other User via Assignable interface)
 *  - Tracking marks scored by students (future use)
 *
 * Implements the Assignable interface to allow flexible assignment to a User.
 */
public class Module implements Assignable {

    // ---------------------- FIELDS ----------------------

    /** Unique code for the module (e.g., CS101) */
    private String moduleCode;

    /** Name of the module (e.g., Introduction to Programming) */
    private String moduleName;

    /** Course code of the module this module belongs to */
    private String courseCode;

    /** Semester the module is taught */
    private int semester;

    /** Number of credits for the module */
    private int credits;

    @Override
    public void assignTo(Object object) {

    }

    @Override
    public Object getAssignee() {
        return this.getModuleCode();
    }

    @Override
    public boolean isAssigned() {
        return false;
    }

    @Override
    public void unassign() {

    }

    /** Academic level of the module */
    private int level;

    /** File representing the module outline (syllabus) */
    private File moduleOutline;

    /** Marks scored by a student in this module */
    private double marksScored;

    /** Lecturer assigned to teach this module */
    private Lecturer moduleLecturer;

    // ---------------------- CONSTRUCTOR ----------------------

    /**
     * Constructs a Module object with the specified parameters.
     *
     * @param moduleCode  unique module code
     * @param moduleName  name/title of the module
     * @param courseCode  course code this module belongs to
     * @param level       academic level of the module
     * @param semester    semester the module is taught
     * @param credits     number of credits for the module
     */
    public Module(String moduleCode, String moduleName,
                  String courseCode, int level, int semester, int credits) {
        this.moduleCode = moduleCode;
        this.moduleName = moduleName;
        this.courseCode = courseCode;
        this.level = level;
        this.semester = semester;
        this.credits = credits;
    }

    // ---------------------- GETTERS & SETTERS ----------------------

    public String getModuleCode() { return moduleCode; }
    public void setModuleCode(String moduleCode) { this.moduleCode = moduleCode; }

    public String getModuleName() { return moduleName; }
    public void setModuleName(String moduleName) { this.moduleName = moduleName; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public double getMarksScored() { return marksScored; }
    public void setMarksScored(double marksScored) { this.marksScored = marksScored; }

    public Lecturer getModuleLecturer() { return moduleLecturer; }
    public void setModuleLecturer(Lecturer moduleLecturer) { this.moduleLecturer = moduleLecturer; }

    public File getModuleOutline() { return moduleOutline; }

    /**
     * Sets the module outline file using a file path.
     * Prints a warning if the file does not exist.
     *
     * @param moduleOutlinePath path to the module outline file
     */
    public void setModuleOutline(String moduleOutlinePath) {
        File moduleFile = new File(moduleOutlinePath);
        if (!moduleFile.exists()) {
            System.out.println("Module Outline does not exist at: " + moduleOutlinePath);
        } else {
            this.moduleOutline = moduleFile;
        }
    }

    public void setModuleOutline(File moduleOutline) { this.moduleOutline = moduleOutline; }

    // ---------------------- TO STRING ----------------------

    @Override
    public String toString() {
        String lecturerInfo = (moduleLecturer != null)
                ? moduleLecturer.getFirstname() + " " + moduleLecturer.getLastname()
                : "Unassigned";
        return moduleCode + " - " + moduleName + " (Lecturer: " + lecturerInfo + ")";
    }

    // ---------------------- ASSIGNABLE INTERFACE METHODS ----------------------

}
