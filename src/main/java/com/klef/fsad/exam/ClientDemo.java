package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert Course");
        System.out.println("2. View Course by ID");

        int choice = sc.nextInt();

        if(choice == 1)
        {
            Course c = new Course();

            System.out.println("Enter Course Name:");
            c.setName(sc.next());

            System.out.println("Enter Description:");
            c.setDescription(sc.next());

            System.out.println("Enter Status:");
            c.setStatus(sc.next());

            c.setDate(new Date());

            session.beginTransaction();
            session.save(c);
            session.getTransaction().commit();

            System.out.println("Course Inserted Successfully");
        }

        else if(choice == 2)
        {
            System.out.println("Enter Course ID:");
            int id = sc.nextInt();

            Course c = session.get(Course.class, id);

            if(c != null)
            {
                System.out.println("ID: " + c.getId());
                System.out.println("Name: " + c.getName());
                System.out.println("Description: " + c.getDescription());
                System.out.println("Status: " + c.getStatus());
                System.out.println("Date: " + c.getDate());
            }
            else
            {
                System.out.println("Course Not Found");
            }
        }

        session.close();
        sf.close();
    }
}