package com.example.dao;

import com.example.entity.Student;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class StudentDAO {

    // CREATE
    public void saveStudent(Student student) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(student);
            tx.commit();
        }
    }

    // READ (by ID)
    public Student getStudent(int id) {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            return session.get(Student.class, id);
        }
    }

    // READ ALL
    public List<Student> getAllStudents() {
        try (Session session = HibernateUtil.getFactory().openSession()) {
            return session.createQuery("from Student", Student.class).list();
        }
    }

    // UPDATE
    public void updateStudent(Student student) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(student);
            tx.commit();
        }
    }

    // DELETE
    public boolean deleteStudent(int id) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getFactory().openSession()) {

            Student student = session.get(Student.class, id);

            if (student == null) {
                return false;
            }

            tx = session.beginTransaction();
            session.delete(student);
            tx.commit();

            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }
}
