package CourseManagement;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * Assessment
 * ---------------------------------------------------------
 * Represents an assessment (exam, assignment, quiz) for a module.
 * Responsibilities include:
 *  - Storing assessment details: title, type, module, date, total marks
 *  - Managing student grades for this assessment
 *  - Calculating statistics (average, pass rate)
 */
public class Assessment {

    // ---------------------- FIELDS ----------------------

    /** Unique assessment ID */
    private String assessmentId;

    /** Assessment title (e.g., "Midterm Exam", "Project 1") */
    private String title;

    /** Type of assessment (e.g., "Exam", "Assignment", "Quiz") */
    private String type;

    /** Module this assessment belongs to */
    private Module module;

    /** Date of the assessment */
    private LocalDate date;

    /** Total marks possible for this assessment */
    private double totalMarks;

    /** Map of Student ID to Grade */
    private Map<String, Double> studentGrades;

    // ---------------------- CONSTRUCTOR ----------------------

    /**
     * Constructs an Assessment object.
     *
     * @param assessmentId unique assessment identifier
     * @param title        assessment title
     * @param type         assessment type (Exam, Assignment, Quiz, etc.)
     * @param module       module this assessment belongs to
     * @param date         date of the assessment
     * @param totalMarks   total marks possible
     */
    public Assessment(String assessmentId, String title, String type, 
                     Module module, LocalDate date, double totalMarks) {
        this.assessmentId = assessmentId;
        this.title = title;
        this.type = type;
        this.module = module;
        this.date = date;
        this.totalMarks = totalMarks;
        this.studentGrades = new HashMap<>();
    }

    // ---------------------- GETTERS & SETTERS ----------------------

    public String getAssessmentId() { return assessmentId; }
    public void setAssessmentId(String assessmentId) { this.assessmentId = assessmentId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Module getModule() { return module; }
    public void setModule(Module module) { this.module = module; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public double getTotalMarks() { return totalMarks; }
    public void setTotalMarks(double totalMarks) { this.totalMarks = totalMarks; }

    public Map<String, Double> getStudentGrades() { return studentGrades; }

    // ---------------------- METHODS ----------------------

    /**
     * Assigns a grade to a student for this assessment.
     *
     * @param studentId the student's ID
     * @param marks     the marks obtained
     */
    public void gradeStudent(String studentId, double marks) {
        if (marks < 0 || marks > totalMarks) {
            System.out.println("Invalid marks. Must be between 0 and " + totalMarks);
            return;
        }
        studentGrades.put(studentId, marks);
    }

    /**
     * Gets a student's grade for this assessment.
     *
     * @param studentId the student's ID
     * @return the marks obtained, or -1 if not graded
     */
    public double getStudentGrade(String studentId) {
        return studentGrades.getOrDefault(studentId, -1.0);
    }

    /**
     * Calculates the average grade for this assessment.
     *
     * @return average grade, or 0 if no grades
     */
    public double calculateAverage() {
        if (studentGrades.isEmpty()) return 0.0;
        double sum = studentGrades.values().stream().mapToDouble(Double::doubleValue).sum();
        return sum / studentGrades.size();
    }

    /**
     * Calculates the pass rate (assuming 50% is passing).
     *
     * @return pass rate as a percentage
     */
    public double calculatePassRate() {
        if (studentGrades.isEmpty()) return 0.0;
        long passCount = studentGrades.values().stream()
                .filter(marks -> marks >= (totalMarks * 0.5))
                .count();
        return (passCount * 100.0) / studentGrades.size();
    }

    // ---------------------- TO STRING ----------------------

    @Override
    public String toString() {
        return assessmentId + " - " + title + " (" + type + ") [" + 
               module.getModuleCode() + "] - " + date + " [" + totalMarks + " marks]";
    }
}
