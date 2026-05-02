package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Shipment s1 = new Shipment("Electronics", new Date(), "Dispatched", "Hyderabad", 20.5);
        Shipment s2 = new Shipment("Clothes", new Date(), "Pending", "Chennai", 10.0);
        Shipment s3 = new Shipment("Books", new Date(), "Delivered", "Delhi", 5.5);

        session.save(s1);
        session.save(s2);
        session.save(s3);

        tx.commit();
        session.close();

        System.out.println("Inserted 3 Records Successfully");

        
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        int deleteId = s2.getId();   // deleting only 1 record (Clothes)

        Query query = session2.createQuery("DELETE FROM Shipment WHERE id = :sid");
        query.setParameter("sid", deleteId);

        int result = query.executeUpdate();

        if (result > 0)
            System.out.println("Deleted Successfully (ID: " + deleteId + ")");
        else
            System.out.println("Record Not Found");

        tx2.commit();
        session2.close();
    }
}