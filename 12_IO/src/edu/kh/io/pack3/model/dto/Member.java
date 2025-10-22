package edu.kh.io.pack3.model.dto;

import java.io.Serializable;


// Serializable 인터페이스는 '마커 인터페이스' 로서,
// 추상메소드가 하나도 없다.
// 상속만 받아도 입/출력이 가능하다는 의미(표시)만 제공함
// 컨트롤 눌러서 Serializable 확인해보기
public class Member implements Serializable{
	
	private static final long serialVersionUID = 1L;
	// 직렬화된 객체를 다시 복원할 때(역직렬화)
	 // 원래 클래스와 현재 클래스가 동일한 버전인지 확인하는 식별자임
	 // 없다면 JVM 이 자동 생성해주지만, 명시적으로 쓰는 것이 권장됨
	
	
	// 필드
	private String id;
	private String pw;
	private String name;
	private int age;
	
	public Member() {}

	public Member(String id, String pw, String name, int age) {
		super();
		this.id = id;
		this.pw = pw;
		this.name = name;
		this.age = age;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPw() {
		return pw;
	}

	public void setPw(String pw) {
		this.pw = pw;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Member [id=" + id + ", pw=" + pw + ", name=" + name + ", age=" + age + "]";
	}
	

}
