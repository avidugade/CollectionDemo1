package com.tka.july13;

public class Student {
	
	private int roll;
	private String name;
	private double marks;
	
	
	public Student() {
		super();
	}


	public Student(int roll, String name, int marks) {
		super();
		this.roll = roll;
		this.name = name;
		this.marks = marks;
	}


	public int getRoll() {
		return roll;
	}


	public void setRoll(int roll) {
		this.roll = roll;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public double getMarks() {
		return marks;
	}


	public void setMarks(int marks) {
		this.marks = marks;
	}


	@Override
	public String toString() {
		return " [roll=" + roll + ", name=" + name + ", marks=" + marks + "]";
	}
	
	
	
	
	
	
	
	

}
