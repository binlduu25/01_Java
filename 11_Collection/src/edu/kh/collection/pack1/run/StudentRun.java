package edu.kh.collection.pack1.run;

import edu.kh.collection.pack1.model.service.StudentBasic;

public class StudentRun {

	public static void main(String[] args) {
		
		// StudentService run = new StudentService();
		new StudentBasic().ex1();
		// new StudentService().displayMenu();
		
		/*
		// 정렬 예시
		
		List<Integer> numberList = new ArrayList<>();
		
		numberList.add(5); // 0
		numberList.add(3); // 1
		numberList.add(1); // 2
		numberList.add(4); // 3
		numberList.add(2); // 4
		
		// 정렬 전 : [5, 3, 1, 4, 2]
		
		Collections.sort(numberList); // Collections 클래스의 sort 메소드 활용
		
		// 정렬 후 : [1, 2, 3, 4, 5]
		
		System.out.println(numberList);
		
		// Integer 는 이미 Comparable 을 상속받아 compareTo() 를 정의한 상태이기에 정렬을 위해 별도의 작업을 할 필요가 없다.
		*/
	}
	
}
