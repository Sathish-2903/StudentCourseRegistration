package com.glenwood.dao;

import com.glenwood.entity.Course;
import com.glenwood.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class CourseDAO {

    public void addCourse(Course course) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.persist(course);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Failed to add course: " + e.getMessage());
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public Course getCourseById(int courseId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Course.class, courseId);
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch course: " + e.getMessage());
        }
    }

    public List<Course> getAllCourses() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Course> query = session.createQuery("FROM Course", Course.class);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch courses: " + e.getMessage());
        }
    }

    public boolean existsByCourseCode(String courseCode) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                    "SELECT COUNT(c) FROM Course c WHERE c.courseCode = :courseCode", Long.class);
            query.setParameter("courseCode", courseCode);
            return query.uniqueResult() > 0;
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify course code: " + e.getMessage());
        }
    }

    public void updateCourse(Course course) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.merge(course);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Failed to update course: " + e.getMessage());
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public void deleteCourse(int courseId) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            Course course = session.get(Course.class, courseId);
            if (course != null) {
                session.remove(course);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Failed to delete course: " + e.getMessage());
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public Course getCourseWithStudents(int courseId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Course course = session.get(Course.class, courseId);
            if (course != null) {
                // Force lazy loading of students within an open session
                course.getStudents().size();
            }
            return course;
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch course with students: " + e.getMessage());
        }
    }
}
