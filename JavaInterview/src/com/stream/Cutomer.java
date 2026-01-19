package com.stream;

import java.util.Objects;

public class Cutomer {
	
	private int id;
	private String name;
	private String deptname;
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
	public String getDeptname() {
		return deptname;
	}
	public void setDeptname(String deptname) {
		this.deptname = deptname;
	}
	public Cutomer(int id, String name, String deptname) {
		super();
		this.id = id;
		this.name = name;
		this.deptname = deptname;
	}
	
	
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return Objects.hash(id,name);
	}
   @Override
	public boolean equals(Object obj) {
		if(this==obj) return true;
		if(!(obj instanceof  Cutomer)) return false;
		Cutomer c=(Cutomer) obj;
		return id==c.id  && Objects.equals(name, c.name);
}
	@Override
	public String toString() {
		return "Cutomer [id=" + id + ", name=" + name + ", deptname=" + deptname + "]";
	}
	

}
