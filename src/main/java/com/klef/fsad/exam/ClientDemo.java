package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {
        int generatedId = insertCourse();
        viewCourseById(generatedId);
        HibernateUtil.shutdown();
    }

    private static int insertCourse() {
        Course course = new Course("Full Stack Application Development", "End-sem exam practice record",
                new Date(), "ACTIVE");

        Transaction transaction = null;
        int generatedId;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(course);
            transaction.commit();
            generatedId = course.getId();
            System.out.println("Inserted Course. Auto-generated ID = " + generatedId);
            return generatedId;
        } catch (Exception exception) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Failed to insert Course record", exception);
        }
    }

    private static void viewCourseById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Course course = session.get(Course.class, id);

            if (course != null) {
                System.out.println("Fetched Course by ID: " + id);
                System.out.println(course);
            } else {
                System.out.println("No course found with ID: " + id);
            }
        }
    }
}
