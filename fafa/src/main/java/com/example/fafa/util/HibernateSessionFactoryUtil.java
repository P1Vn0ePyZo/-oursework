package com.example.fafa.util;

import com.example.fafa.model.ComponentType;
import com.example.fafa.model.Computer;
import com.example.fafa.model.PerformanceMeasurement;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateSessionFactoryUtil {
    private static SessionFactory sessionFactory;

    private HibernateSessionFactoryUtil() {}

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration configuration = new Configuration();
                configuration.configure("hibernate.cfg.xml");

                // Добавляем аннотированные классы сущностей
                configuration.addAnnotatedClass(ComponentType.class);
                configuration.addAnnotatedClass(Computer.class);
                configuration.addAnnotatedClass(PerformanceMeasurement.class);

                sessionFactory = configuration.buildSessionFactory();
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("Ошибка при создании SessionFactory: " + e.getMessage(), e);
            }
        }
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}