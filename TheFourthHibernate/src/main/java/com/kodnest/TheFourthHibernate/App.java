package com.kodnest.TheFourthHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
    	
    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	
    	Session session = factory.openSession();
    	
    	Transaction transaction = session.beginTransaction();
    	
    	System.out.println("Enter id of student to update name and email update");
    	
    	int id = sc.nextInt();
    	Student obj = session.get(Student.class, id);
    	
    	if(obj != null) {
    		System.out.println("Enter name and email");
    		String name = sc.next();
    		String email = sc.next();
    		obj.setName(name);
    		obj.setEmail(email);
    		session.merge(obj);
    		System.out.println("Updated Successfully");
    	} else {
    		System.out.println("Student nhi hai");
    	}
    	
    	transaction.commit();
    	session.close();
    	factory.close();
    }
}
