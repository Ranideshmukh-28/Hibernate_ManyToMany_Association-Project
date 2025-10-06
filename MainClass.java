package com.main;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Departments;
import com.entity.Employees;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Employees.class);
		cfg.addAnnotatedClass(Departments.class);
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		
		Departments dept = new Departments();
		dept.setDepartment_id(1);
		dept.setDepartmentName("Developer");
		dept.setLocation("Nagpur");
		
		Departments dept1 = new Departments();
		dept1.setDepartment_id(2);
		dept1.setDepartmentName("Testing");
		dept1.setLocation("Pune");
		
		Employees e = new Employees();
		e.setEmployeeName("Rani");
		
		Employees e1 = new Employees();
		e1.setEmployeeName("Aditya");
		e1.setDepartment("Testing");
		
		Employees e2 = new Employees();
		e2.setEmployeeName("Rutuja");
		e2.setDepartment("Developer");
		
		List<Departments> d = new ArrayList();
		d.add(dept);
		d.add(dept1);
		
		e.setDept(d);
		e1.setDept(d);
		e2.setDept(d);
		
		List<Employees> emp = new ArrayList();
		emp.add(e);
		emp.add(e1);
		emp.add(e2);
		
		dept.setEmp(emp);
		dept1.setEmp(emp);
		
		ss.persist(dept);
		ss.persist(dept1);

		
		System.out.println("Data is inserted...");
		
		tr.commit();
		ss.close();

	}

}
