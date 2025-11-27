package com.tka.july13;

public class studentdb {
	
	private int roll;
	private String Name;
	public studentdb() {
		super();
	}
	public studentdb(int roll, String name) {
		super();
		this.roll = roll;
		this.Name = name;
	}
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	@Override
	public String toString() {
		return   Name;
	}
	
//	public String toString() {
//		return "studentdb [roll=" + roll + ", Name=" + Name + "]";
//	}
	
	
	
	
	
	
	
	
	
	
	
}


