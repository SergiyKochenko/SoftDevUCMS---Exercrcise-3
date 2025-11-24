package CourseManagement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Assessment class
 */
class AssessmentTest {

    private Assessment assessment;
    private Module testModule;

    @BeforeEach
    void setUp() {
        // Create a test module (moduleCode, moduleName, courseCode, level, semester, credits)
        testModule = new Module("CS101", "Introduction to Programming", "BSC-CS", 1, 1, 15);
        
        // Create test assessment
        assessment = new Assessment("EXAM001", "Midterm Exam", "Exam",
                testModule, LocalDate.of(2024, 3, 15), 100.0);
    }

    // ==================== CONSTRUCTOR TESTS ====================

    @Test
    @DisplayName("Assessment should be created with correct properties")
    void testAssessmentCreation() {
        assertEquals("EXAM001", assessment.getAssessmentId());
        assertEquals("Midterm Exam", assessment.getTitle());
        assertEquals("Exam", assessment.getType());
        assertEquals(testModule, assessment.getModule());
        assertEquals(LocalDate.of(2024, 3, 15), assessment.getDate());
        assertEquals(100.0, assessment.getTotalMarks());
        assertNotNull(assessment.getStudentGrades());
        assertTrue(assessment.getStudentGrades().isEmpty());
    }

    // ==================== GRADING TESTS ====================

    @Test
    @DisplayName("Grade a single student")
    void testGradeStudent() {
        assessment.gradeStudent("STU001", 85.0);
        assertEquals(85.0, assessment.getStudentGrade("STU001"));
    }

    @Test
    @DisplayName("Grade multiple students")
    void testGradeMultipleStudents() {
        assessment.gradeStudent("STU001", 80.0);
        assessment.gradeStudent("STU002", 90.0);
        assessment.gradeStudent("STU003", 70.0);
        
        assertEquals(80.0, assessment.getStudentGrade("STU001"));
        assertEquals(90.0, assessment.getStudentGrade("STU002"));
        assertEquals(70.0, assessment.getStudentGrade("STU003"));
    }

    @Test
    @DisplayName("Update existing grade")
    void testGradeUpdate() {
        assessment.gradeStudent("STU001", 75.0);
        assertEquals(75.0, assessment.getStudentGrade("STU001"));
        
        // Update the grade
        assessment.gradeStudent("STU001", 85.0);
        assertEquals(85.0, assessment.getStudentGrade("STU001"));
    }

    @Test
    @DisplayName("Get grade for ungraded student")
    void testGetUngradedStudentGrade() {
        assertEquals(-1.0, assessment.getStudentGrade("STU999"));
    }

    // ==================== AVERAGE MARKS TESTS ====================

    @Test
    @DisplayName("Calculate average marks for multiple students")
    void testAverageMarks() {
        assessment.gradeStudent("STU001", 80.0);
        assessment.gradeStudent("STU002", 90.0);
        assessment.gradeStudent("STU003", 70.0);
        
        double average = assessment.calculateAverage();
        assertEquals(80.0, average, 0.01);
    }

    @Test
    @DisplayName("Calculate average with no grades")
    void testAverageWithNoGrades() {
        double average = assessment.calculateAverage();
        assertEquals(0.0, average);
    }

    @Test
    @DisplayName("Calculate average with single grade")
    void testAverageWithSingleGrade() {
        assessment.gradeStudent("STU001", 95.0);
        double average = assessment.calculateAverage();
        assertEquals(95.0, average);
    }

    @Test
    @DisplayName("Calculate average with varying marks")
    void testAverageWithVaryingMarks() {
        assessment.gradeStudent("STU001", 100.0);
        assessment.gradeStudent("STU002", 0.0);
        assessment.gradeStudent("STU003", 50.0);
        
        double average = assessment.calculateAverage();
        assertEquals(50.0, average, 0.01);
    }

    // ==================== PASS RATE TESTS ====================

    @Test
    @DisplayName("Calculate pass rate with mixed results")
    void testPassRate() {
        assessment.gradeStudent("STU001", 80.0);  // Pass (>50% of 100)
        assessment.gradeStudent("STU002", 60.0);  // Pass
        assessment.gradeStudent("STU003", 40.0);  // Fail
        assessment.gradeStudent("STU004", 30.0);  // Fail
        
        double passRate = assessment.calculatePassRate();
        assertEquals(50.0, passRate, 0.01);  // 2 out of 4 passed
    }

    @Test
    @DisplayName("Calculate pass rate with all passing")
    void testPassRateAllPass() {
        assessment.gradeStudent("STU001", 90.0);
        assessment.gradeStudent("STU002", 85.0);
        assessment.gradeStudent("STU003", 70.0);
        
        double passRate = assessment.calculatePassRate();
        assertEquals(100.0, passRate);
    }

    @Test
    @DisplayName("Calculate pass rate with all failing")
    void testPassRateAllFail() {
        assessment.gradeStudent("STU001", 40.0);
        assessment.gradeStudent("STU002", 30.0);
        assessment.gradeStudent("STU003", 20.0);
        
        double passRate = assessment.calculatePassRate();
        assertEquals(0.0, passRate);
    }

    @Test
    @DisplayName("Calculate pass rate with no grades")
    void testPassRateNoGrades() {
        double passRate = assessment.calculatePassRate();
        assertEquals(0.0, passRate);
    }

    @Test
    @DisplayName("Calculate pass rate at threshold (50%)")
    void testPassRateAtThreshold() {
        assessment.gradeStudent("STU001", 50.0);  // Exactly 50% should pass
        assessment.gradeStudent("STU002", 49.9);  // Just below should fail
        
        double passRate = assessment.calculatePassRate();
        assertEquals(50.0, passRate, 0.01);
    }

    @Test
    @DisplayName("Calculate pass rate with boundary marks")
    void testPassRateBoundary() {
        assessment.gradeStudent("STU001", 100.0);  // Maximum
        assessment.gradeStudent("STU002", 0.0);    // Minimum
        
        double passRate = assessment.calculatePassRate();
        assertEquals(50.0, passRate, 0.01);
    }

    // ==================== GETTER/SETTER TESTS ====================

    @Test
    @DisplayName("Test setAssessmentId")
    void testSetAssessmentId() {
        assessment.setAssessmentId("EXAM999");
        assertEquals("EXAM999", assessment.getAssessmentId());
    }

    @Test
    @DisplayName("Test setTitle")
    void testSetTitle() {
        assessment.setTitle("Final Exam");
        assertEquals("Final Exam", assessment.getTitle());
    }

    @Test
    @DisplayName("Test setType")
    void testSetType() {
        assessment.setType("Assignment");
        assertEquals("Assignment", assessment.getType());
    }

    @Test
    @DisplayName("Test setModule")
    void testSetModule() {
        Module newModule = new Module("CS102", "Data Structures", "BSC-CS", 1, 2, 15);
        assessment.setModule(newModule);
        assertEquals(newModule, assessment.getModule());
    }

    @Test
    @DisplayName("Test setDate")
    void testSetDate() {
        LocalDate newDate = LocalDate.of(2024, 6, 1);
        assessment.setDate(newDate);
        assertEquals(newDate, assessment.getDate());
    }

    @Test
    @DisplayName("Test setTotalMarks")
    void testSetTotalMarks() {
        assessment.setTotalMarks(50.0);
        assertEquals(50.0, assessment.getTotalMarks());
    }

    // ==================== EDGE CASES ====================

    @Test
    @DisplayName("Test grading with assessment of 50 total marks")
    void testDifferentTotalMarks() {
        Assessment assessment50 = new Assessment("QUIZ001", "Quiz 1", "Quiz",
                testModule, LocalDate.now(), 50.0);
        
        assessment50.gradeStudent("STU001", 45.0);
        assessment50.gradeStudent("STU002", 20.0);
        
        double passRate = assessment50.calculatePassRate();
        assertEquals(50.0, passRate, 0.01);  // 45/50 > 50%, 20/50 < 50%
    }

    @Test
    @DisplayName("Test large number of students")
    void testLargeNumberOfStudents() {
        for (int i = 1; i <= 100; i++) {
            assessment.gradeStudent("STU" + String.format("%03d", i), i % 101);
        }
        
        double average = assessment.calculateAverage();
        double passRate = assessment.calculatePassRate();
        
        assertNotEquals(0.0, average);
        assertNotEquals(0.0, passRate);
        assertTrue(passRate >= 0 && passRate <= 100);
    }

    @Test
    @DisplayName("Test toString method")
    void testToString() {
        String result = assessment.toString();
        assertTrue(result.contains("EXAM001"));
        assertTrue(result.contains("Midterm Exam"));
        assertTrue(result.contains("CS101"));
    }
}
