package com.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="Employee_Details")
public class EmployeeDetails {

	
	@Id
	@Column (name="Employee_Id")
	private int id;
	@Column (name="Employee_Name",nullable=false,length=100)
	private String name;
	@Column (name="Employee_Salary",nullable=false,length=100000)
	private double salary;
	@Column (name="Employee_Deptno",nullable=false,length=100000)
	private int deptno;
	public EmployeeDetails(int id, String name, double salary, int deptno) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.deptno = deptno;
	}
	public EmployeeDetails()
	{
		
	}
	@Override
	public String toString() {
		return "EmployeeDetails [id=" + id + ", name=" + name + ", salary=" + salary + ", deptno=" + deptno + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public int getDeptno() {
		return deptno;
	}
	public void setDeptno(int deptno) {
		this.deptno = deptno;
	}
	

}
