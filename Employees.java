package com.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class Employees {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int employee_id;
	private String employeeName;
	private String department;
	
	
	@ManyToMany(mappedBy = "emp")
	List<Departments> dept;
	
	public int getEmployee_id() {
		return employee_id;
	}
	public void setEmployee_id(int employee_id) {
		this.employee_id = employee_id;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	
	public List<Departments> getDept() {
		return dept;
	}
	
	public void setDept(List<Departments> dept) {
		this.dept = dept;
	}
	public Employees() {
		
		// TODO Auto-generated constructor stub
	}
	
	public Employees(int employee_id, String employeeName, String department) {
		super();
		this.employee_id = employee_id;
		this.employeeName = employeeName;
		this.department = department;
	}
	
	@Override
	public String toString() {
		return "Employees [employee_id=" + employee_id + ", employeeName=" + employeeName + ", department=" + department
				+ "]";
	}
	

}
