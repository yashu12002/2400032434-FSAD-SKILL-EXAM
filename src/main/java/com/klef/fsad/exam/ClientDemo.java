package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

    private static SessionFactory factory =
        new Configuration().configure().buildSessionFactory();
    //  ↑ Reads hibernate.cfg.xml and creates the session factory

    // OPERATION I: Insert a Project
    public static void insertProject() {
        Session session = factory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();

            Project project = new Project(
                "Smart Campus System",
                "A system to digitize campus operations",
                new Date(),       // today's date
                "Active",
                "Dr. Ramesh Kumar",
                150000.00,
                8,
                new Date(System.currentTimeMillis() + 180L*24*60*60*1000)
            );

            session.save(project);  // Saves to DB
            tx.commit();
            System.out.println("INSERT SUCCESS! ID = " + project.getId());
            System.out.println(project);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // OPERATION II: View a Project by ID
    public static void viewProjectById(int id) {
        Session session = factory.openSession();
        try {
            Project project = session.get(Project.class, id);
            if (project != null) {
                System.out.println("FOUND: " + project);
            } else {
                System.out.println("No project found with ID: " + id);
            }
        } finally {
            session.close();
        }
    }

    public static void main(String[] args) {
        System.out.println("--- OPERATION I: INSERT ---");
        insertProject();

        System.out.println("--- OPERATION II: VIEW BY ID ---");
        viewProjectById(1);

        factory.close();
    }
}
