package edu.kh.exception.model.service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionService {

	// 예외 : 소스코드의 수정으로 해결 가능한 오류

	// 예외는 2종류로 구분
	// 1) Unchecked Exception : 선택적 예외 처리, 실행 시 확인 가능하다. (ex. RuntimeException 등)
	// 2) Checked Exception : 필수적 예외 처리, 해결하지 않으면 코드가 굴러가지 않는다. (ex. IOException 등)

	private Scanner sc = new Scanner(System.in);

	public void ex1() {

		// 두 정수를 입력 받아 나누기한 몫을 출력

		System.out.print("1번째 정수 : ");
		int num1 = sc.nextInt();
		System.out.print("2번째 정수 : ");
		int num2 = sc.nextInt();

		// 오류 발생 예상
		// java.util.InputMismatchException - int 형 아닌 다른 자료형 입력 시 발생
		// java.lang.ArithmeticException: / by zero - 나누는 값(num2)에 0 입력 시 발생

		// -> 예외 처리 예시 1 (if 문으로)

		// if ( num2 != 0) {
		// System.out.print("결과 : " + num1 / num2);
		// }else {
		// System.out.println("0으로 나눌 수 없음");
		// }

		// =====================

		// -> 예외 처리 예시 2 (try / catch 문)
		try { // try 구문 안에는 예외가 발생할 것 같은(우려가 되는) 코드를 예상하여 작성
			System.out.print("결과 : " + num1 / num2);
			// -> num2 에 0이 입력되었을 때 산술적 예외 발생 우려 있음.

		} catch (ArithmeticException e) { // try 애서 발생된 예외를 catch 문의 "매개변수" e(임의)로 잡음
			// e 를 사용하여 예외 추적 코드를 작성할 수도 있다.
			// -> 해당 예외를 어떻게 해결할지 작성하는 구문
			// Exception e 가 자동완성 시 완성된다. Exception 이 예외 계열의 최고 조상이기 때문에 가능은 하나,
			// 보다 자세하게 예외처리를 하기 위해 ArithmeticExecption 으로 고친 상태
			System.out.println("0으로 나눌 수 없음");
			e.printStackTrace();
			// printStackTrace : 매개변수 e 로 발생한 예외에 대한 메소드와 위치에 대한 모든 내용 출력(예외발생지점 추적)
		}

		// 발생하는 예외 중 일부 예외 try-catch 사용하지 않아도 if - else 예외 상황 방지 가능
		// 일부 예외 == 대부분 Unchecked Exception

	}

	public void ex2() { // 여러가지 예외에 대한 처리 방법

		try {

			System.out.print("1번째 정수 : ");
			int num1 = sc.nextInt(); // InputMismatchException 에러 발생 가능성 있음
			System.out.print("2번째 정수 : ");
			int num2 = sc.nextInt(); // InputMismatchException 에러 발생 가능성 있음
			System.out.print("결과 : " + num1 / num2); // ArithmeticException 발생 가능성 있음

			String str = null;
			System.out.println(str.charAt(0)); // NullPointerException 발생 (str이 null인데 char로 접근하면 없는 값임)

		}

		// catch(RuntimeException e) {
		// System.out.println("잡았다!");
		// }
		// 여러 개의 catch 로 예외처리가 가능하나, 상속관계를 고려해야 함
		// 위의 RuntimeException 은 InputMismatchException, NullPointerException,
		// ArithmeticException 의 부모이기 때문에 코드 흐름 상
		// 첫 번째로 잡히게 되고, 아래 두 개의 catch 에서 걸리지 않는다.
		// 따라서 맨 마지막에 위치해야 함

		catch (InputMismatchException e) { // InputMismatchException 만 잡아서 처리하겠다는 뜻 import 필요
			System.out.println("타입에 맞는 값만 입력하세요.");
		} catch (ArithmeticException e) {
			System.out.println("0으로 나눌 수 없습니다");
		} catch (RuntimeException e) {
			System.out.println("잡았다!");
		} catch (Exception e) { // 예외처리 최상위 클래스
			System.out.println("뭔지 모르겠으나 예외 발생하여 처리함");
			e.printStackTrace();
		}

		// 다형성 - 업캐스팅 : 부모타입 참조변수로 자시객체 참조
		// -> 상위 타입의 예외 클래스르 catch 구문에 작성하면 다형성 업캐스팅에 의해
		// 모든 후손 예외 클래스를 잡아서 한번에 처리 가능
		// 위 예제(ex2)의 경우 세세하게 하나씩 잡아서 처리함

	}

	public void ex3() {

		// try - catch -finally
		// finally t: try 구문에서 예외 유무 관계없이 무조건 수행

		try {
			System.out.print("1번째 정수 : ");
			int num1 = sc.nextInt();
			System.out.print("2번째 정수 : ");
			int num2 = sc.nextInt();
			System.out.print("결과 : " + num1 / num2);

		} catch (Exception e) {

			// 매개변수 e : 예외 관련된 정보 + 예외 관련 기능
			System.out.println(getClass()); // 어떤 예외 클래스인가?
			// class java.lang.Ari..

			System.out.println(e.getMessage()); // 예외 발생 시 출력된 내용
			// / by zero

			System.out.println(e); // e.toString()

			e.printStackTrace(); // 상세히 예외 추적해주는 메소드
		} finally {
			System.out.println("무조건 수행됨");
			sc.close(); // 스캐너 통로 닫아 메모리 누수 방지
		}

		// try-with-resources : finally 에서 일일이 close() 호출하지 않아도 자동으로 리소스 닫아주는 방식

        try (Scanner sc = new Scanner(System.in)) { // try 옆에 소괄호 후 Scanner 를 넣어주어도 사용 가능하다.
        	
			System.out.println("이름 : ");
			String name = sc.next();
			System.out.println("안녕 ~ " + name);
		} catch (Exception e) {
			System.out.println("예외 발생 : " + e.getMessage());
		}

	}

	public void ex4() {
		try {
			methodA();
		} catch (Exception e) {
			System.out.println("methodC에서부터 발생한 예외를 ex4에서 처리");
			e.printStackTrace();
		}

	}

	public void methodA() throws Exception {
		methodB();
	}

	public void methodB() throws IOException {
        methodC(); // methodC 에서 넘겨받음
	}

    public void methodC() throws FileNotFoundException{
    	
		// throws : 호출한 메소드에게 예외를 던짐(예외처리 위임)
		// throw : 예외 강제 발생 구문

		throw new FileNotFoundException();
	}

    public void ex5() throws UserException{
		// 특정 상황 발생..
		// -> 해당 상황에 맞춘 특별한 예외 발생시키고자 하지만 java의 클래스 중 마땅한 게 없을 때
		// 사용자가 원하는 모양새의 예외 클래스를 작성 가능
		// -> 사용자 정의 예외 ㅡ클래스
		// userException
		
        // UserException
        throw new UserException("내가 만든 예외 처리해라");
	}

}
