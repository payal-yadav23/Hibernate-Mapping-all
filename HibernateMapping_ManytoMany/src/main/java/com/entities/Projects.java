package com.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Projects {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int proj_id;
	private String projName;

	@ManyToMany(mappedBy = "project")

	List<Employees> emp;

	public Projects() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Projects(int proj_id, String projName, List<Employees> emp) {
		super();
		this.proj_id = proj_id;
		this.projName = projName;
		this.emp = emp;
	}

	public int getProj_id() {
		return proj_id;
	}

	public void setProj_id(int proj_id) {
		this.proj_id = proj_id;
	}

	public String getProjName() {
		return projName;
	}

	public void setProjName(String projName) {
		this.projName = projName;
	}

	public List<Employees> getEmp() {
		return emp;
	}

	public void setEmp(List<Employees> emp) {
		this.emp = emp;
	}

	@Override
	public String toString() {
		return "Projects [proj_id=" + proj_id + ", projName=" + projName + ", emp=" + emp + "]";
	}

}
