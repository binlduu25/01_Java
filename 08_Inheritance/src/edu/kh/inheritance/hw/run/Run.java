package edu.kh.inheritance.hw.run;

import java.util.Scanner;

import edu.kh.inheritance.hw.model.Employee;
import edu.kh.inheritance.hw.model.Student;

public class Run {
	
	public static void main(String[] args) {
		
		Student [] students = new Student[3]; // 객체 배열 생성
		
		students[0] = new Student("홍길동", 20, 178.2, 70.0, 1, "정보시스템공학과");
		students[1] = new Student("김말똥", 22, 165.4, 62.3, 2, "시스템공학과");
		students[2] = new Student("김개순", 25, 131.7, 74.6, 3, "정보공학과");
		
		for(Student temp : students) {
			System.out.println(temp.information());
		}
		
		
		
		// 최대 10명의 사원 정보를 기록할 수 있게 객체 배열 할당
		Employee[] emps = new Employee[10];
		
		// 반복문을 사용하여 키보드로 사원 정보를 입력받도록 구현
		// 2명 정도의 사원 정보를 입력 받아 각 객체에 저장하고
		// 현재까지 기록된 사원들의 정보 출력
		
		Scanner sc = new Scanner(System.in);
		
		int count = 0;
		
		while(true) {
			System.out.print("이름 : ");
			String name = sc.next();
			
			System.out.print("나이 : ");
			int age = sc.nextInt();
			
			System.out.print("신장 : ");
			double height = sc.nextDouble();
			
			System.out.print("몸무게 : ");
			double weight = sc.nextDouble();
			
			System.out.print("급여 : ");
			int salary = sc.nextInt();
			
			System.out.print("부서 : ");
			String dept = sc.next();
			
		 	emps[count] = new Employee(name, age, height, weight, 
		 								salary, dept);
		 	count++;
			
		 	if(count == emps.length) { // 배열이 꽉 찼으면 반복 종료
		 		break;
		 	}
		 	
		 	// 추가 여부 묻기
		 	System.out.print("계속 추가하시겠습니까?(y/n) : ");
		 	String str = sc.next().toUpperCase(); // Y / y  , N / n
		 	// String.toUpperCase() : 소문자 -> 대문자
		 	// String.toLowerCase() : 대문자 -> 소문자
		 	
		 	// 방법 1) if(str.equals("N") || str.equals("n"))
			// 방법 2) toUpperCase() / toLowerCase() 사용
		 	if(str.equals("N")) break;
		 	
		 	// 방법 3) equalsIgnoreCase() : 문자열 비교 메서드, 
		 	// 		대소문자를 구분하지 않고 두 문자열이 같은지 비교
		 	// if(str.equalsIgnoreCase("n")) break;
			
		} // while문 끝
		
		// 현재까지 기록된 사원들의 정보를 출력
		// [박보건,null,null,null,null,null,null,null,null,null]
		for(Employee emp : emps) {
			if(emp == null) break; // NullPointerException 방지
			System.out.println( emp.information() );
		}
				
		
		
	}

}
