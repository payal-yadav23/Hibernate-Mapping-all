package com.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class Employees {

	@Id
	private int emp_id;
	private String empName;
	private String role;

	@ManyToMany
	@JoinTable(name = "employee_project")
	List<Projects> project;

	public Employees() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employees(int emp_id, String empName, String role, List<Projects> project) {
		super();
		this.emp_id = emp_id;
		this.empName = empName;
		this.role = role;
		this.project = project;
	}

	public int getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public List<Projects> getProject() {
		return project;
	}

	public void setProject(List<Projects> project) {
		this.project = project;
	}

	@Override
	public String toString() {
		return "Employees [emp_id=" + emp_id + ", empName=" + empName + ", role=" + role + ", project=" + project + "]";
	}

}
