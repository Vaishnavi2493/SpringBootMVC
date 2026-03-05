package com.aadiandjava.controller;

public class Student 
{
	
	private int id;
	
	private String name;
	
	private String std;
	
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

	public String getStd() {
		return std;
	}

	public void setStd(String std) {
		this.std = std;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}

	public Student(int id, String name, String std, double marks) {
		super();
		this.id = id;
		this.name = name;
		this.std = std;
		this.marks = marks;
	}

	private double marks;

}
