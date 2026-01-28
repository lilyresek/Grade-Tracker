import java.util.ArrayList;

/**
 * Handles helper methods for MainProgram to use.
 *
 * @author Lily Resek
 *
 */
public final class StudentClass {

    /**
     * Initializes the private String variable for the StudentClass.
     */
    private String name = "";

    /**
     * Initializes the private ArrayList variable for the StudentClass.
     */
    private ArrayList<Integer> grades = new ArrayList<>();

    /**
     * This is the constructor method for StudentClass.
     *
     * @param name
     *            the name of the student passed to the constructor
     */
    public StudentClass(String name) {
        this.name = name;
        this.grades = new ArrayList<Integer>();
    }

    /**
     * Returns boolean variable to MainProgram depending on whether the entered
     * grade is between 0 and 100.
     *
     * @return success The boolean variable we return to MainProgram
     * @param grade
     *            The grade of the student passed from MainProgram
     */
    public boolean addGrade(int grade) {

        boolean success;
        if (grade >= 0.0 && grade <= 100.0) {
            this.grades.add(grade);
            success = true;
        } else {
            success = false;
        }
        return success;
    }

    /**
     * Averages the student's entered grades.
     *
     * @return average The average grade.
     */
    public double getAverage() {
        double average = 0.0;
        double sum = 0.0;
        int i = 0;

        if (this.grades.size() == 0) {
            average = 0.0;
        }

        while (i < this.grades.size()) {
            sum = sum + this.grades.get(i);
            i++;
        }
        average = sum / this.grades.size();
        return average;
    }

    /**
     * Converts a student's percentage to a letter grade.
     *
     * @return letterGrade The letter grade of the student.
     */
    public String getLetterGrade() {
        String letterGrade = "";
        double grade = this.getAverage();
        if (grade >= 90.0) {
            letterGrade = "A";
        } else if (grade >= 80.0) {
            letterGrade = "B";
        } else if (grade >= 70.0) {
            letterGrade = "C";
        } else if (grade >= 60.0) {
            letterGrade = "D";
        } else {
            letterGrade = "F";
        }
        return letterGrade;
    }

    /**
     * This is what prints the student information, and is returned to
     * MainProgram.
     */
    @Override
    public String toString() {

        String studentInfo = "";
        studentInfo = "Name: " + this.name + "\nAverage: " + this.getAverage()
                + "\nLetter Grade: " + this.getLetterGrade();
        return studentInfo;
    }

}
