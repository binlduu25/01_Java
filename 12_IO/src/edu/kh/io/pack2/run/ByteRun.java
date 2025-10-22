package edu.kh.io.pack2.run;

import edu.kh.io.pack2.model.service.ByteService;

public class ByteRun {

	public static void main(String[] args) {
		
		// 1. 불변성(Immutable)의 String
		
		 // 1-1. new 연산자
			String str1 = new String("Hello");
			String str2 = new String("Hello");
			System.out.println(System.identityHashCode(str1)); // 메모리 주소 확인용
			System.out.println(System.identityHashCode(str2));
			
			// -> str1 과 str2 의 주소가 다르다
			 // str1 : 681842940
			 // str2 : 1392838282
			
			
		 // 1-2. 리터럴 표기법	
			String str3 = "Hello";
			String str4 = "Hello";
			System.out.println(System.identityHashCode(str3));
			System.out.println(System.identityHashCode(str4));
			
			// -> String 상수 pool 에서 만들었기에 주소값이 같다.
			 // str3 : 523429237
			 // str4 : 523429237
			 // 리터럴 표기법 시, Hello 라는 문자를 pool 에서 조회하고 같을 시 같은 주소값 설정됨
			
		 // 1-3. 블변성 테스트
			str1 = str1 + "world";
			System.out.println(System.identityHashCode(str1));
			// -> 위의 str1 과 비교 시 주소값이 다르다. 불변성 확인
			 // str1 : 468121027
			 // new 연산자로 만들었든 리터럴 표기법으로 만들었든 모두 불변성은 동일 적용
		
		// 2. 가변성(Mutable)의 StringBuilder, StringBuffer 
			// 둘의 차이는 동기화/비동기화 의 차이 
			// 단일스레드 환경에서는 StringBuilder 가 조금 더 효율적
			
			// 변수 설정
			StringBuilder sb = new StringBuilder();
			System.out.println(System.identityHashCode(sb)); // 1804094807
			
			// 이제 sb 에 문자열 대입
			 // .append() 를 사용하여야 함
			sb.append("Hello World!");
			sb.append("12345");
			System.out.println(System.identityHashCode(sb)); // 1804094807
			
			// 문자열 대입 전과 후의 주소값이 같다
			 // 즉, 문자열의 잦은 변경이 있을 때는 StringBuilder 또는 StringBuffer 를 사용하는 것이 메모리 낭비를 줄일 수 있다.
			
			
			// ByteService 실행 관련
			ByteService bsRun = new ByteService();
			// bsRun.fileByteOutput();
			// bsRun.bufferedFileByteOutput();
			// bsRun.fileByteInput();
			// bsRun.bufferedFileByteInput();
			bsRun.fileCopy();
		
		
	}

}
