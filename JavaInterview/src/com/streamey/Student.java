package com.streamey;

public class Student {

	private int id;
	private String name;
	private int markes;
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
	public int getMarkes() {
		return markes;
	}
	public void setMarkes(int markes) {
		this.markes = markes;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", markes=" + markes + "]";
	}
	
}
