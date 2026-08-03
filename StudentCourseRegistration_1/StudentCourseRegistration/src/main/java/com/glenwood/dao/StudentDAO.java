package com.glenwood.dao;

import com.glenwood.entity.Course;
import com.glenwood.entity.Student;
import com.glenwood.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class StudentDAO {

    public void addStudent(Student student) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.persist(student);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Failed to add student: " + e.getMessage());
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public Student getStudentById(int studentId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Student.class, studentId);
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch student: " + e.getMessage());
        }
    }

    public List<Student> getAllStudents() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Student> query = session.createQuery("FROM Student", Student.class);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch students: " + e.getMessage());
        }
    }

    public boolean existsByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                    "SELECT COUNT(s) FROM Student s WHERE s.email = :email", Long.class);
            query.setParameter("email", email);
            return query.uniqueResult() > 0;
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify email: " + e.getMessage());
        }
    }

    public void updateStudent(Student student) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.merge(student);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Failed to update student: " + e.getMessage());
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public void deleteStudent(int studentId) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            Student student = session.get(Student.class, studentId);
            if (student != null) {
                session.remove(student);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Failed to delete student: " + e.getMessage());
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public void enrollStudentInCourse(int studentId, int courseId) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            Student student = session.get(Student.class, studentId);
            if (student == null) {
                throw new RuntimeException("Student with ID " + studentId + " does not exist.");
            }

            Course course = session.get(Course.class, courseId);
            if (course == null) {
                throw new RuntimeException("Course with ID " + courseId + " does not exist.");
            }

            if (student.getCourses().contains(course)) {
                throw new RuntimeException("Student is already enrolled in this course.");
            }

            student.getCourses().add(course);
            session.merge(student);

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException(e.getMessage());
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public void removeEnrollment(int studentId, int courseId) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            Student student = session.get(Student.class, studentId);
            if (student == null) {
                throw new RuntimeException("Student with ID " + studentId + " does not exist.");
            }

            Course course = session.get(Course.class, courseId);
            if (course == null) {
                throw new RuntimeException("Course with ID " + courseId + " does not exist.");
            }

            if (!student.getCourses().contains(course)) {
                throw new RuntimeException("No such enrollment exists for this student and course.");
            }

            student.getCourses().remove(course);
            session.merge(student);

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException(e.getMessage());
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public Student getStudentWithCourses(int studentId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Student student = session.get(Student.class, studentId);
            if (student != null) {
                // Force lazy loading of courses within an open session
                student.getCourses().size();
            }
            return student;
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch student with courses: " + e.getMessage());
        }
    }
}
