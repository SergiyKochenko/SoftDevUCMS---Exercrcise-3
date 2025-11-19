package CourseManagement;

import java.util.ArrayList;
import java.util.List;

/**
 * AssessmentManagement
 * ---------------------------------------------------------
 * Manages all assessments in the UCMS system.
 * Responsibilities include:
 *  - Creating new assessments
 *  - Storing and retrieving assessments
 *  - Finding assessments by module or ID
 */
public class AssessmentManagement {

    // ---------------------- FIELDS ----------------------

    /** Container for all assessments in the system */
    public static List<Assessment> assessmentsContainer = new ArrayList<>();

    // ---------------------- METHODS ----------------------

    /**
     * Adds a new assessment to the system.
     *
     * @param assessment the assessment to add
     */
    public static void addAssessment(Assessment assessment) {
        if (assessment == null) {
            System.out.println("Cannot add null assessment.");
            return;
        }
        assessmentsContainer.add(assessment);
    }

    /**
     * Finds an assessment by its ID.
     *
     * @param assessmentId the assessment ID to search for
     * @return the Assessment object, or null if not found
     */
    public static Assessment findAssessmentById(String assessmentId) {
        for (Assessment assessment : assessmentsContainer) {
            if (assessment.getAssessmentId().equalsIgnoreCase(assessmentId)) {
                return assessment;
            }
        }
        return null;
    }

    /**
     * Gets all assessments for a specific module.
     *
     * @param moduleCode the module code
     * @return list of assessments for that module
     */
    public static List<Assessment> getAssessmentsByModule(String moduleCode) {
        List<Assessment> moduleAssessments = new ArrayList<>();
        for (Assessment assessment : assessmentsContainer) {
            if (assessment.getModule().getModuleCode().equalsIgnoreCase(moduleCode)) {
                moduleAssessments.add(assessment);
            }
        }
        return moduleAssessments;
    }

    /**
     * Removes an assessment from the system.
     *
     * @param assessmentId the assessment ID to remove
     * @return true if removed, false if not found
     */
    public static boolean removeAssessment(String assessmentId) {
        Assessment assessment = findAssessmentById(assessmentId);
        if (assessment != null) {
            assessmentsContainer.remove(assessment);
            return true;
        }
        return false;
    }

    /**
     * Gets all assessments in the system.
     *
     * @return list of all assessments
     */
    public static List<Assessment> getAllAssessments() {
        return new ArrayList<>(assessmentsContainer);
    }
}
