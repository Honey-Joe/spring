
package com.example.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.example.model.Student;

@Repository
public class StudentRepository {

    private final SessionFactory sessionFactory;

    public StudentRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    // Get all students
    public List<Student> findAll() {

        Session session =
                sessionFactory.getCurrentSession();

        return session.createQuery(
                "FROM Student", Student.class
        ).getResultList();
    }

    // Find student by ID
    public Student findById(int id) {

        return sessionFactory
                .getCurrentSession()
                .find(Student.class, id);
    }

    // Insert student
    public void save(Student student) {

        sessionFactory
                .getCurrentSession()
                .persist(student);
    }

    // Update student
    public void update(Student student) {

        sessionFactory
                .getCurrentSession()
                .merge(student);
    }

    // Delete student
    public void delete(int id) {

        Session session =
                sessionFactory.getCurrentSession();

        Student student = session.find(Student.class, id);

        if (student != null) {
            session.remove(student);
        }
    }
}
