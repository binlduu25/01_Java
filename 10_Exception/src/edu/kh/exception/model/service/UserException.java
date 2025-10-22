package edu.kh.exception.model.service;


// 사용자 정의 예외 클래스
// 사용자 정의 예외 클래스를 작성할 땐 Exception 무조건 상속받아야 함

public class UserException extends Exception{ 

	public UserException() {} // 기본 생성자

	public UserException(String message) {
		super(message);
        // -> 전달한 메시지와 예외에 대한 모든 내용을 콘솔에 출력해주는 역할의 생성자
        // -> Throwable 생성자까지 전달
	}
	
}
