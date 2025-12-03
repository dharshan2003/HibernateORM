package com.company.HibernateORM;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.company.HibernateORM.Util.HibernateUtil;
import com.company.HibernateORM.model.Student;

public class App {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Create and persist a Student
        Student s1 = new Student("niti", "niti@gmail.com", "hibernatecourse");
        session.persist(s1);

        // Retrieve and display
        Student data = session.get(Student.class, s1.getId());
        System.out.println("Data id : " + data);

        tx.commit();
        session.close();
        HibernateUtil.getSessionFactory().close();
    }
}
