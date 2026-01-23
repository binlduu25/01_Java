package edu.kh.hw2.model.dto;

public class Employee extends Person{
	
	private String position;
	
	public void Employee() {}

	public Employee(String id, String name, String position) {
		super(id, name);
		this.position = position;
	}
	
	
	
	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	@Override
	public String getInfo() {
		return "id : " + id + " / name : " + name + " / position : " + position;
	}
	
	
}
