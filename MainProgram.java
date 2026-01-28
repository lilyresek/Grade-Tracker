import java.util.ArrayList;

import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Prompts user with 4 choices regarding information about students.
 *
 * @author Lily Resek
 *
 */
public final class MainProgram {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private MainProgram() {
    }

    /**
     * Adds the student names to the array and passes it to StudentClass.
     *
     * @param students
     *            the array list of student names
     * @param in
     *            input writer from main method
     * @param out
     *            output writer from main method
     *
     */
    private static void addStudent(ArrayList<StudentClass> students, SimpleReader in,
            SimpleWriter out) {
        out.println("Please enter the name of the student: ");
        String name = in.nextLine();
        students.add(new StudentClass(name));
    }

    /**
     * Asks the user for student index and grade, and stores that information to
     * the array, and passes it through the addGrade method in StudentClass.
     *
     * @param students
     *            the array list of students
     * @param in
     *            input writer from main method
     * @param out
     *            output writer from main method
     */
    private static void addStudentGrade(ArrayList<StudentClass> students, SimpleReader in,
            SimpleWriter out) {
        out.println("Please enter the student index: ");
        int index = in.nextInteger() - 1;

        if (index < 0 || index > students.size()) {
            out.println("Invalid index.");
            return;
        }

        out.println("Enter grade: ");
        int grade = in.nextInteger();

        boolean success = students.get(index).addGrade(grade);

        if (!success) {
            out.println("Grade must be between 0 and 100");
        }
    }

    /**
     * Uses an 'for each' loop to run through, and print, the information for
     * the students in StudentClass.
     *
     * @param students
     *            the array list of student names
     * @param out
     *            output writer from main method
     */
    private static void viewStudents(ArrayList<StudentClass> students, SimpleWriter out) {

        int i = 1;
        for (StudentClass s : students) {
            out.print("Student " + i + ": ");
            out.println(s.toString());
            i++;
        }
    }

    /**
     * The main method runs the loop of asking and getting user input.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        int choice = 0;
        boolean replay = true;
        ArrayList<StudentClass> students = new ArrayList<>();

        /*
         * Prints selections during the loop
         */
        while (replay) {
            out.println("1. Add student");
            out.println("2. Add grade to student");
            out.println("3. View all students");
            out.println("4. Exit");
            out.println("Please select a choice: ");
            choice = in.nextInteger();

            /*
             * Runs through the possible options the user may enter, and passes
             * information to methods.
             */
            if (choice < 1 || choice > 4) {
                out.println("Invalid input. Please enter a number 1-4");
            } else if (choice == 4) {
                replay = false;
            } else if (choice == 1) {
                addStudent(students, in, out);
            } else if (choice == 2) {
                addStudentGrade(students, in, out);
            } else {
                viewStudents(students, out);
            }
        }
        /*
         * Close input and output streams
         */
        in.close();
        out.close();
    }

}
