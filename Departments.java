package com.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class Departments {
	
	@Id
	private int Department_id;
	private String DepartmentName;
	private String Location;
	
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(name = "emp_dep",
	           joinColumns= @JoinColumn(name="Department_id"),  
	           inverseJoinColumns=@JoinColumn(name="employee_id"))
	List<Employees> emp;
	
	public int getDepartment_id() {
		return Department_id;
	}
	public void setDepartment_id(int department_id) {
		Department_id = department_id;
	}
	public String getDepartmentName() {
		return DepartmentName;
	}
	public void setDepartmentName(String departmentName) {
		DepartmentName = departmentName;
	}
	public String getLocation() {
		return Location;
	}
	public void setLocation(String location) {
		Location = location;
	}
	
	public List<Employees> getEmp() {
		return emp;
	}
	
	public void setEmp(List<Employees> emp) {
		this.emp = emp;
	}
	
	public Departments() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Departments(int department_id, String departmentName, String location) {
		super();
		Department_id = department_id;
		DepartmentName = departmentName;
		Location = location;
	}
	
	@Override
	public String toString() {
		return "Departments [Department_id=" + Department_id + ", DepartmentName=" + DepartmentName + ", Location="
				+ Location + "]";
	}
	
	

}
