package com.example.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory factory;

    static {
        factory = new Configuration()
                    .configure()   // loads hibernate.cfg.xml
                    .buildSessionFactory();
    }

    public static SessionFactory getFactory() {
        return factory;
    }
}
