package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Supplier s = new Supplier();
        s.setName("HARI");
        s.setDescription("Electronics");
        s.setStatus("Active");
        s.setDate(new Date());

        session.save(s);

        Supplier s1 = session.get(Supplier.class, 1);
        if(s1 != null)
        {
            s1.setName("Updated");
            s1.setStatus("Inactive");
            session.update(s1);
        }

        tx.commit();
        session.close();
        sf.close();
    }
}
