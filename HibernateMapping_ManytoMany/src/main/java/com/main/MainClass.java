package com.main;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entities.Employees;
import com.entities.Projects;

public class MainClass {

	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Employees.class);
		cfg.addAnnotatedClass(Projects.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Projects proj1 = new Projects();
		proj1.setProjName("Java App");

		Projects proj2 = new Projects();
		proj2.setProjName("Hardware");

		Projects proj3 = new Projects();
		proj3.setProjName("Business");

		ArrayList<Projects> list1 = new ArrayList<Projects>();
		list1.add(proj1);
		list1.add(proj2);
		list1.add(proj3);

		Employees emp1 = new Employees();
		emp1.setEmp_id(1001);
		emp1.setEmpName("Ross");
		emp1.setRole("Java Developer");
		emp1.setProject(list1);

		Employees emp2 = new Employees();
		emp2.setEmp_id(1002);
		emp2.setEmpName("Monica");
		emp2.setRole("Support Engineer");
		emp2.setProject(list1);

		Employees emp3 = new Employees();
		emp3.setEmp_id(1003);
		emp3.setEmpName("Chandler");
		emp3.setRole("Finance");
		emp3.setProject(list1);

		ArrayList<Employees> list2 = new ArrayList<Employees>();
		list2.add(emp1);
		list2.add(emp2);
		list2.add(emp3);

		ss.persist(proj1);
		ss.persist(proj2);
		ss.persist(proj3);
		ss.persist(emp1);
		ss.persist(emp2);
		ss.persist(emp3);

		proj1.setEmp(list2);
		proj2.setEmp(list2);
		proj3.setEmp(list2);

		tr.commit();
		ss.close();

		System.out.println("Data Inserted..!!");

	}
}
