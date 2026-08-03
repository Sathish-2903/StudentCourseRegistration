package com.glenwood.service;

import com.glenwood.dao.CourseDAO;
import com.glenwood.dao.StudentDAO;
import com.glenwood.entity.Course;
import com.glenwood.entity.Student;

import java.util.List;
import java.util.regex.Pattern;

public class StudentCourseService {

    private final StudentDAO studentDAO = new StudentDAO();
    private final CourseDAO courseDAO = new CourseDAO();

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final Pattern PHONE_PATTERN = Pattern.compile("^[0-9]{10}$");

    // ---------------------- Student Module ----------------------

    public void addStudent(String studentName, String email, String phone) {
        validateName(studentName);
        validateEmail(email);
        validatePhone(phone);

        if (studentDAO.existsByEmail(email)) {
            throw new RuntimeException("A student with this email already exists.");
        }

        Student student = new Student(studentName.trim(), email.trim(), phone.trim());
        studentDAO.addStudent(student);
    }

    public Student getStudentById(int studentId) {
        Student student = studentDAO.getStudentById(studentId);
        if (student == null) {
            throw new RuntimeException("Student with ID " + studentId + " not found.");
        }
        return student;
    }

    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    public void updateStudent(int studentId, String studentName, String email, String phone) {
        Student student = getStudentById(studentId);

        validateName(studentName);
        validateEmail(email);
        validatePhone(phone);

        if (!student.getEmail().equalsIgnoreCase(email) && studentDAO.existsByEmail(email)) {
            throw new RuntimeException("A student with this email already exists.");
        }

        student.setStudentName(studentName.trim());
        student.setEmail(email.trim());
        student.setPhone(phone.trim());

        studentDAO.updateStudent(student);
    }

    public void deleteStudent(int studentId) {
        getStudentById(studentId);
        studentDAO.deleteStudent(studentId);
    }

    // ---------------------- Course Module ----------------------

    public void addCourse(String courseName, String courseCode, String duration) {
        validateName(courseName);
        validateNotEmpty(courseCode, "Course code");
        validateNotEmpty(duration, "Duration");

        if (courseDAO.existsByCourseCode(courseCode)) {
            throw new RuntimeException("A course with this course code already exists.");
        }

        Course course = new Course(courseName.trim(), courseCode.trim(), duration.trim());
        courseDAO.addCourse(course);
    }

    public Course getCourseById(int courseId) {
        Course course = courseDAO.getCourseById(courseId);
        if (course == null) {
            throw new RuntimeException("Course with ID " + courseId + " not found.");
        }
        return course;
    }

    public List<Course> getAllCourses() {
        return courseDAO.getAllCourses();
    }

    public void updateCourse(int courseId, String courseName, String courseCode, String duration) {
        Course course = getCourseById(courseId);

        validateName(courseName);
        validateNotEmpty(courseCode, "Course code");
        validateNotEmpty(duration, "Duration");

        if (!course.getCourseCode().equalsIgnoreCase(courseCode) && courseDAO.existsByCourseCode(courseCode)) {
            throw new RuntimeException("A course with this course code already exists.");
        }

        course.setCourseName(courseName.trim());
        course.setCourseCode(courseCode.trim());
        course.setDuration(duration.trim());

        courseDAO.updateCourse(course);
    }

    public void deleteCourse(int courseId) {
        getCourseById(courseId);
        courseDAO.deleteCourse(courseId);
    }

    // ---------------------- Enrollment Module ----------------------

    public void enrollStudentInCourse(int studentId, int courseId) {
        studentDAO.enrollStudentInCourse(studentId, courseId);
    }

    public Student getStudentWithCourses(int studentId) {
        Student student = studentDAO.getStudentWithCourses(studentId);
        if (student == null) {
            throw new RuntimeException("Student with ID " + studentId + " not found.");
        }
        return student;
    }

    public Course getCourseWithStudents(int courseId) {
        Course course = courseDAO.getCourseWithStudents(courseId);
        if (course == null) {
            throw new RuntimeException("Course with ID " + courseId + " not found.");
        }
        return course;
    }

    public void removeEnrollment(int studentId, int courseId) {
        studentDAO.removeEnrollment(studentId, courseId);
    }

    // ---------------------- Validation Helpers ----------------------

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new RuntimeException("Name cannot be empty.");
        }
    }

    private void validateNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException(fieldName + " cannot be empty.");
        }
    }

    private void validateEmail(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email.trim()).matches()) {
            throw new RuntimeException("Invalid email format.");
        }
    }

    private void validatePhone(String phone) {
        if (phone == null || !PHONE_PATTERN.matcher(phone.trim()).matches()) {
            throw new RuntimeException("Phone number must be exactly 10 digits.");
        }
    }
}
