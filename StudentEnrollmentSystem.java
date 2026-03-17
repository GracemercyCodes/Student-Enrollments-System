/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.JOptionPane;
/**
 *
 * @author gmrgk
 */
/*
 */
    


public class StudentEnrollmentSystem {
    final int MAX_STUDENTS = 100;
    String[] studentNames;
    double[] studentGPA;
    String[] studentMajors;
    int studentCount;

    StudentEnrollmentSystem() {
        studentNames = new String[MAX_STUDENTS];
        studentGPA = new double[MAX_STUDENTS];
        studentMajors = new String[MAX_STUDENTS];
        studentCount = 0;
    }

    // Method to start the enrollment system
    public void run() {
        populateInitialData();
        boolean exit = false;

        // Main loop for the enrollment system
        while (!exit) {
            String choice = JOptionPane.showInputDialog(null, 
                "Choose an option:\n" +
                "1. Add New Student\n" +
                "2. View Student Information\n" +
                "3. View All Students' Information\n" +
                "4. FAQ\n" +
                "5. Exit");

            // Correct user input and perform the corresponding action
            if (choice != null && !choice.isEmpty()) {
                if (choice.equals("1")) {
                    addNewStudent();
                } else if (choice.equals("2")) {
                    viewStudentInformation();
                } else if (choice.equals("3")) {
                    viewAllStudentsInformation();
                } else if (choice.equals("4")) {
                    showFAQ();
                } else if (choice.equals("5")) {
                    exit = true;
                    JOptionPane.showMessageDialog(null, "Exiting program.");
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid choice. Please select a number from 1 to 5.");
                }
            } else {
                // If the user closes the dialog without choosing an option
                exit = true;
            }
        }
    }

    // Method to initialize some sample student data
    void populateInitialData() {
        addStudent("John Doe", 3.5, "Computer Science");
        addStudent("Jane Smith", 3.2, "Biology");
    }

    // Method to add a new student
    public void addNewStudent() {
        String name;
        double gpa = 0;
        String major;

        // Loop to ensure valid input for student GPA
        boolean validGPA = false;
        while (!validGPA) {
            String gpaInput = JOptionPane.showInputDialog("Enter student GPA:");
            if (gpaInput != null && !gpaInput.isEmpty()) {
                try {
                    gpa = Double.parseDouble(gpaInput);
                    if (gpa >= 0 && gpa <= 4.0) { // Validate GPA range
                        validGPA = true;
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid GPA. Please enter a value between 0.0 and 4.0.");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid GPA format. Please enter a number.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "GPA cannot be empty. Please try again.");
            }
        }

        name = JOptionPane.showInputDialog("Enter student name (First Last):");
        major = JOptionPane.showInputDialog("Enter student major:");

        addStudent(name, gpa, major);
        JOptionPane.showMessageDialog(null, "Student added successfully.");
    }

    // Method to add a student to the system
    void addStudent(String name, double gpa, String major) {
        if (studentCount < MAX_STUDENTS) {
            studentNames[studentCount] = name;
            studentGPA[studentCount] = gpa;
            studentMajors[studentCount] = major;
            studentCount++;
        } else {
            JOptionPane.showMessageDialog(null, "Maximum number of students reached. Cannot add new student.");
        }
    }

    // Method to view information for a specific student
    void viewStudentInformation() {
        String name = JOptionPane.showInputDialog("Enter student name (First Last):");
        int index = findStudentIndex(name);

        if (index != -1) {
            JOptionPane.showMessageDialog(null,
                "Student Information:\n" +
                "Name: " + studentNames[index] + "\n" +
                "GPA: " + studentGPA[index] + "\n" +
                "Major: " + studentMajors[index]);
        } else {
            JOptionPane.showMessageDialog(null, "Student not found.");
        }
    }

    // Method to view information for all students
    void viewAllStudentsInformation() {
        if (studentCount == 0) {
            JOptionPane.showMessageDialog(null, "No students enrolled yet.");
            return;
        }

        StringBuilder allStudentsInfo = new StringBuilder();
        allStudentsInfo.append("All Students' Information:\n");

        for (int i = 0; i < studentCount; i++) {
            allStudentsInfo.append("Student ").append(i + 1).append(":\n")
                .append("Name: ").append(studentNames[i]).append("\n")
                .append("GPA: ").append(studentGPA[i]).append("\n")
                .append("Major: ").append(studentMajors[i]).append("\n\n");
        }

        JOptionPane.showMessageDialog(null, allStudentsInfo.toString());
    }

    // Method to display FAQ
    void showFAQ() {
        String faq = "Frequently Asked Questions (FAQ):\n\n" +
                     "Q: How many students can be enrolled?\n" +
                     "A: The maximum number of students that can be enrolled is 100.\n\n" +
                     "Q: What information do I need to provide to add a student?\n" +
                     "A: You need to provide the student's name, GPA, and major.\n\n" +
                     "Q: Can I view information for all enrolled students?\n" +
                     "A: Yes, you can choose the 'View All Students' Information' option.\n\n" +
                     "Q: How can I exit the program?\n" +
                     "A: You can choose the 'Exit' option from the main menu.";

        JOptionPane.showMessageDialog(null, faq);
    }

    // Method to find the index of a student by name
    int findStudentIndex(String name) {
        for (int i = 0; i < studentCount; i++) {
            if (studentNames[i].equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }

    // Main method to start the program
    public static void main(String[] args) {
        StudentEnrollmentSystem enrollmentSystem = new StudentEnrollmentSystem();
        enrollmentSystem.run();
    }
}
