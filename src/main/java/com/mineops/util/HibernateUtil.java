package com.mineops.util;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;





public class HibernateUtil {
private static final SessionFactory sessionFactory=buiSessionFactory();
private static SessionFactory buiSessionFactory() {
	try {
		return new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		
	}catch(Exception ex) {
	System.out.println(ex.getMessage());
	throw new ExceptionInInitializerError(ex);

	}
}
public static SessionFactory getSessionFactory() {
	return sessionFactory;
}
public static void shutdown() {
	getSessionFactory().close();
}
}
