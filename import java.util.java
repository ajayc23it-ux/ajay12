import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Student Grade Management System
 * ---------------------------------
 * A console-based Java program to input and manage student grades.
 * Features:
 *   - Add students and record multiple subject grades for each
 *   - Calculate each student's average, highest, and lowest score
 *   - Calculate class-wide average, highest, and lowest score
 *   - Display a full summary report of all students
 *
 * Data storage: ArrayList<Student>, where each Student holds an
 * ArrayList<Double> of grades.
 */
public class StudentGradeManager {

    // ---------------------------------------------------------
    // Student class: represents one student and their grades
    // ---------------------------------------------------------
    static class Student {
        private final String name;
        private final String rollNumber;
        private final List<Double> grades;

        public Student(String name, String rollNumber) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.grades = new ArrayList<>();
        }

        public String getName() {
            return name;
        }

        public String getRollNumber() {
            return rollNumber;
        }

        public List<Double> getGrades() {
            return grades;
        }

        public void addGrade(double grade) {
            grades.add(grade);
        }

        public double getAverage() {
            if (grades.isEmpty()) return 0.0;
            double sum = 0;
            for (double g : grades) sum += g;
            return sum / grades.size();
        }

        public double getHighest() {
            if (grades.isEmpty()) return 0.0;
            double max = grades.get(0);
            for (double g : grades) if (g > max) max = g;
            return max;
        }

        public double getLowest() {
            if (grades.isEmpty()) return 0.0;
            double min = grades.get(0);
            for (double g : grades) if (g < min) min = g;
            return min;
        }

        public String getLetterGrade() {
            double avg = getAverage();
            if (avg >= 90) return "A";
            if (avg >= 80) return "B";
            if (avg >= 70) return "C";
            if (avg >= 60) return "D";
            return "F";
        }
    }

    // ---------------------------------------------------------
    // Main program state and logic
    // ---------------------------------------------------------
    private static final List<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=========================================");
        System.out.println("   STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("=========================================");

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addGradesToStudent();
                    break;
                case 3:
                    viewIndividualReport();
                    break;
                case 4:
                    viewSummaryReport();
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number between 1 and 5.\n");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n----------------- MENU -----------------");
        System.out.println("1. Add New Student");
        System.out.println("2. Add Grades for a Student");
        System.out.println("3. View Individual Student Report");
        System.out.println("4. View Summary Report (All Students)");
        System.out.println("5. Exit");
        System.out.println("-----------------------------------------");
    }

    // ---------------------------------------------------------
    // Option 1: Add a new student
    // ---------------------------------------------------------
    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter roll number / ID: ");
        String roll = scanner.nextLine().trim();

        if (findStudent(roll) != null) {
            System.out.println("A student with that roll number already exists.\n");
            return;
        }

        students.add(new Student(name, roll));
        System.out.println("Student \"" + name + "\" added successfully.\n");
    }

    // ---------------------------------------------------------
    // Option 2: Add one or more grades to an existing student
    // ---------------------------------------------------------
    private static void addGradesToStudent() {
        if (students.isEmpty()) {
            System.out.println("No students found. Please add a student first.\n");
            return;
        }

        Student s = selectStudent();
        if (s == null) return;

        System.out.print("How many grades do you want to enter? ");
        int count = readInt("");

        for (int i = 1; i <= count; i++) {
            double grade = readDouble("Enter grade #" + i + " (0-100): ");
            s.addGrade(grade);
        }

        System.out.println("Grades added for " + s.getName() + ".\n");
    }

    // ---------------------------------------------------------
    // Option 3: View a single student's detailed report
    // ---------------------------------------------------------
    private static void viewIndividualReport() {
        if (students.isEmpty()) {
            System.out.println("No students found. Please add a student first.\n");
            return;
        }

        Student s = selectStudent();
        if (s == null) return;

        System.out.println("\n----- Report for " + s.getName() + " (" + s.getRollNumber() + ") -----");
        if (s.getGrades().isEmpty()) {
            System.out.println("No grades recorded yet.");
        } else {
            System.out.println("Grades       : " + s.getGrades());
            System.out.printf("Average Score: %.2f%n", s.getAverage());
            System.out.printf("Highest Score: %.2f%n", s.getHighest());
            System.out.printf("Lowest Score : %.2f%n", s.getLowest());
            System.out.println("Letter Grade : " + s.getLetterGrade());
        }
        System.out.println("-------------------------------------------\n");
    }

    // ---------------------------------------------------------
    // Option 4: Full summary report for every student + class stats
    // ---------------------------------------------------------
    private static void viewSummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No students found. Please add a student first.\n");
            return;
        }

        System.out.println("\n================= SUMMARY REPORT =================");
        System.out.printf("%-15s %-10s %-10s %-10s %-10s %-6s%n",
                "Name", "Roll No", "Average", "Highest", "Lowest", "Grade");
        System.out.println("----------------------------------------------------------------");

        double classSum = 0;
        double classHighest = Double.NEGATIVE_INFINITY;
        double classLowest = Double.POSITIVE_INFINITY;
        int totalGradesCounted = 0;

        for (Student s : students) {
            System.out.printf("%-15s %-10s %-10.2f %-10.2f %-10.2f %-6s%n",
                    s.getName(),
                    s.getRollNumber(),
                    s.getAverage(),
                    s.getHighest(),
                    s.getLowest(),
                    s.getGrades().isEmpty() ? "-" : s.getLetterGrade());

            for (double g : s.getGrades()) {
                classSum += g;
                totalGradesCounted++;
                if (g > classHighest) classHighest = g;
                if (g < classLowest) classLowest = g;
            }
        }

        System.out.println("----------------------------------------------------------------");

        if (totalGradesCounted == 0) {
            System.out.println("No grades have been recorded for any student yet.");
        } else {
            double classAverage = classSum / totalGradesCounted;
            System.out.printf("Class Average Score : %.2f%n", classAverage);
            System.out.printf("Class Highest Score  : %.2f%n", classHighest);
            System.out.printf("Class Lowest Score   : %.2f%n", classLowest);
        }
        System.out.println("Total Students        : " + students.size());
        System.out.println("===================================================\n");
    }

    // ---------------------------------------------------------
    // Helper methods
    // ---------------------------------------------------------
    private static Student findStudent(String roll) {
        for (Student s : students) {
            if (s.getRollNumber().equalsIgnoreCase(roll)) return s;
        }
        return null;
    }

    private static Student selectStudent() {
        System.out.print("Enter the student's roll number: ");
        String roll = scanner.nextLine().trim();
        Student s = findStudent(roll);
        if (s == null) {
            System.out.println("No student found with roll number: " + roll + "\n");
        }
        return s;
    }

    private static int readInt(String prompt) {
        while (true) {
            if (!prompt.isEmpty()) System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(line);
                if (value < 0 || value > 100) {
                    System.out.println("Please enter a value between 0 and 100.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}