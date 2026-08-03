package com.glenwood.app;

import com.glenwood.entity.Course;
import com.glenwood.entity.Student;
import com.glenwood.service.StudentCourseService;
import com.glenwood.util.HibernateUtil;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentCourseService service = new StudentCourseService();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    studentMenu();
                    break;
                case 2:
                    courseMenu();
                    break;
                case 3:
                    enrollmentMenu();
                    break;
                case 4:
                    running = false;
                    System.out.println("\nThank you for using Student Course Registration System.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        HibernateUtil.shutdown();
        scanner.close();
    }

    // ---------------------- Main Menu ----------------------

    private static void printMainMenu() {
        System.out.println("\n==========================================");
        System.out.println(" STUDENT COURSE REGISTRATION SYSTEM");
        System.out.println("==========================================");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
        System.out.println("==========================================");
    }

    // ---------------------- Student Menu ----------------------

    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n------------------------------------------");
            System.out.println(" STUDENT MENU");
            System.out.println("------------------------------------------");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. View All Students");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Back");
            System.out.println("------------------------------------------");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudent();
                    break;
                case 3:
                    viewAllStudents();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addStudent() {
        try {
            System.out.print("Enter Student Name : ");
            String name = scanner.nextLine();
            System.out.print("Enter Email         : ");
            String email = scanner.nextLine();
            System.out.print("Enter Phone (10 digits): ");
            String phone = scanner.nextLine();

            service.addStudent(name, email, phone);
            System.out.println("Student added successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewStudent() {
        try {
            int id = readInt("Enter Student ID: ");
            Student student = service.getStudentById(id);
            printStudentDetails(student);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        try {
            List<Student> students = service.getAllStudents();
            if (students.isEmpty()) {
                System.out.println("No students found.");
                return;
            }
            System.out.println("\n----------------------------------------------------------------------");
            System.out.printf("%-6s %-20s %-25s %-12s%n", "ID", "Name", "Email", "Phone");
            System.out.println("----------------------------------------------------------------------");
            for (Student s : students) {
                System.out.printf("%-6d %-20s %-25s %-12s%n",
                        s.getStudentId(), s.getStudentName(), s.getEmail(), s.getPhone());
            }
            System.out.println("----------------------------------------------------------------------");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateStudent() {
        try {
            int id = readInt("Enter Student ID to update: ");
            service.getStudentById(id);

            System.out.print("Enter New Name  : ");
            String name = scanner.nextLine();
            System.out.print("Enter New Email : ");
            String email = scanner.nextLine();
            System.out.print("Enter New Phone (10 digits): ");
            String phone = scanner.nextLine();

            service.updateStudent(id, name, email, phone);
            System.out.println("Student updated successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteStudent() {
        try {
            int id = readInt("Enter Student ID to delete: ");
            service.deleteStudent(id);
            System.out.println("Student deleted successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------------------- Course Menu ----------------------

    private static void courseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n------------------------------------------");
            System.out.println(" COURSE MENU");
            System.out.println("------------------------------------------");
            System.out.println("1. Add Course");
            System.out.println("2. View Course");
            System.out.println("3. View All Courses");
            System.out.println("4. Update Course");
            System.out.println("5. Delete Course");
            System.out.println("6. Back");
            System.out.println("------------------------------------------");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewCourse();
                    break;
                case 3:
                    viewAllCourses();
                    break;
                case 4:
                    updateCourse();
                    break;
                case 5:
                    deleteCourse();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addCourse() {
        try {
            System.out.print("Enter Course Name : ");
            String name = scanner.nextLine();
            System.out.print("Enter Course Code : ");
            String code = scanner.nextLine();
            System.out.print("Enter Duration     : ");
            String duration = scanner.nextLine();

            service.addCourse(name, code, duration);
            System.out.println("Course added successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewCourse() {
        try {
            int id = readInt("Enter Course ID: ");
            Course course = service.getCourseById(id);
            printCourseDetails(course);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllCourses() {
        try {
            List<Course> courses = service.getAllCourses();
            if (courses.isEmpty()) {
                System.out.println("No courses found.");
                return;
            }
            System.out.println("\n----------------------------------------------------------------------");
            System.out.printf("%-6s %-20s %-15s %-12s%n", "ID", "Name", "Code", "Duration");
            System.out.println("----------------------------------------------------------------------");
            for (Course c : courses) {
                System.out.printf("%-6d %-20s %-15s %-12s%n",
                        c.getCourseId(), c.getCourseName(), c.getCourseCode(), c.getDuration());
            }
            System.out.println("----------------------------------------------------------------------");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateCourse() {
        try {
            int id = readInt("Enter Course ID to update: ");
            service.getCourseById(id);

            System.out.print("Enter New Course Name : ");
            String name = scanner.nextLine();
            System.out.print("Enter New Course Code : ");
            String code = scanner.nextLine();
            System.out.print("Enter New Duration     : ");
            String duration = scanner.nextLine();

            service.updateCourse(id, name, code, duration);
            System.out.println("Course updated successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteCourse() {
        try {
            int id = readInt("Enter Course ID to delete: ");
            service.deleteCourse(id);
            System.out.println("Course deleted successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------------------- Enrollment Menu ----------------------

    private static void enrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n------------------------------------------");
            System.out.println(" ENROLLMENT MENU");
            System.out.println("------------------------------------------");
            System.out.println("1. Enroll Student");
            System.out.println("2. View Student Courses");
            System.out.println("3. View Course Students");
            System.out.println("4. Remove Enrollment");
            System.out.println("5. Back");
            System.out.println("------------------------------------------");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    enrollStudent();
                    break;
                case 2:
                    viewStudentCourses();
                    break;
                case 3:
                    viewCourseStudents();
                    break;
                case 4:
                    removeEnrollment();
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void enrollStudent() {
        try {
            int studentId = readInt("Enter Student ID: ");
            int courseId = readInt("Enter Course ID : ");

            service.enrollStudentInCourse(studentId, courseId);
            System.out.println("Student enrolled successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewStudentCourses() {
        try {
            int studentId = readInt("Enter Student ID: ");
            Student student = service.getStudentWithCourses(studentId);

            System.out.println("\n----------------------------------------------------------------------");
            System.out.println("Student  : " + student.getStudentName() + " (ID: " + student.getStudentId() + ")");
            System.out.println("Email    : " + student.getEmail());
            System.out.println("Phone    : " + student.getPhone());
            System.out.println("----------------------------------------------------------------------");

            if (student.getCourses().isEmpty()) {
                System.out.println("No courses enrolled.");
            } else {
                System.out.printf("%-6s %-20s %-15s %-12s%n", "ID", "Name", "Code", "Duration");
                System.out.println("----------------------------------------------------------------------");
                for (Course c : student.getCourses()) {
                    System.out.printf("%-6d %-20s %-15s %-12s%n",
                            c.getCourseId(), c.getCourseName(), c.getCourseCode(), c.getDuration());
                }
            }
            System.out.println("----------------------------------------------------------------------");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewCourseStudents() {
        try {
            int courseId = readInt("Enter Course ID: ");
            Course course = service.getCourseWithStudents(courseId);

            System.out.println("\n----------------------------------------------------------------------");
            System.out.println("Course   : " + course.getCourseName() + " (ID: " + course.getCourseId() + ")");
            System.out.println("Code     : " + course.getCourseCode());
            System.out.println("Duration : " + course.getDuration());
            System.out.println("----------------------------------------------------------------------");

            if (course.getStudents().isEmpty()) {
                System.out.println("No students enrolled.");
            } else {
                System.out.printf("%-6s %-20s %-25s %-12s%n", "ID", "Name", "Email", "Phone");
                System.out.println("----------------------------------------------------------------------");
                for (Student s : course.getStudents()) {
                    System.out.printf("%-6d %-20s %-25s %-12s%n",
                            s.getStudentId(), s.getStudentName(), s.getEmail(), s.getPhone());
                }
            }
            System.out.println("----------------------------------------------------------------------");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeEnrollment() {
        try {
            int studentId = readInt("Enter Student ID: ");
            int courseId = readInt("Enter Course ID : ");

            service.removeEnrollment(studentId, courseId);
            System.out.println("Enrollment removed successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------------------- Formatted Output Helpers ----------------------

    private static void printStudentDetails(Student student) {
        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("Student ID   : " + student.getStudentId());
        System.out.println("Name         : " + student.getStudentName());
        System.out.println("Email        : " + student.getEmail());
        System.out.println("Phone        : " + student.getPhone());
        System.out.println("----------------------------------------------------------------------");
    }

    private static void printCourseDetails(Course course) {
        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("Course ID    : " + course.getCourseId());
        System.out.println("Name         : " + course.getCourseName());
        System.out.println("Code         : " + course.getCourseCode());
        System.out.println("Duration     : " + course.getDuration());
        System.out.println("----------------------------------------------------------------------");
    }

    // ---------------------- Input Helper ----------------------

    private static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                String input = scanner.nextLine();
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
