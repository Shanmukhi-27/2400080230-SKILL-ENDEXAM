package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // INSERT OPERATION
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        CustomerAccount ca = new CustomerAccount();
        ca.setName("John Doe");
        ca.setDescription("Premium Customer");
        ca.setCreatedDate(new Date());
        ca.setStatus("ACTIVE");

        session.save(ca);
        tx.commit();
        session.close();

        System.out.println("Record Inserted Successfully!");

        // UPDATE OPERATION
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        int idToUpdate = ca.getId(); // use generated ID

        CustomerAccount existing = session2.get(CustomerAccount.class, idToUpdate);

        if (existing != null) 
        {
            existing.setName("John Updated");
            existing.setStatus("INACTIVE");

            session2.update(existing);
            tx2.commit();
            System.out.println("Record Updated Successfully!");
        } 
        else 
        {
            System.out.println("Record Not Found!");
        }

        session2.close();
    }
}}