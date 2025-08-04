package com.fullstack.jpa;

import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Service {

	private static SessionFactory factory = new Configuration().configure().buildSessionFactory();

	public static void main(String[] args) {

		saveData();
	}

	static void saveData() {

		Session session = factory.openSession();

		Transaction transaction = session.beginTransaction();

		Address address1 = new Address("ABC MALL", "PCMC", "MH", "INDIA", 411044);
		Address address2 = new Address("XYZ MALL", "PUNE", "MH", "INDIA", 411028);

		Employee employee = new Employee("LAKSHMI", 99000.96, Arrays.asList(address1, address2));

		session.save(employee);

		transaction.commit();
	}

}
