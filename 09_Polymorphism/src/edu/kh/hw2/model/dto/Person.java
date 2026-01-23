package edu.kh.hw2.model.dto;

public abstract class Person {

	protected String id; // protected 로 해야 후손클래스에서 접근 가능
	protected String name;
	
	public void Person() {}

	public Person(String id, String name) {
		this.id = id;
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public abstract String getInfo();
	
	
	
	
}
