package edu.kh.collection.pack2.model.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

import edu.kh.collection.pack2.model.dto.Person;

public class SetService {
	
	
	/*
	 * Set(집합, 주머니)
	 * - 기본적으로 순서를 유지하지 않음(즉, index 없다)
	 * - 중복데이터 저장하지 않는다
	 * 
	 * Set 인터페이스의 자식 클래스
	 *  1) HashSet : 처리 속도가 빠른 Set (대표적)
	 *  2) LinkedHashSet : 순서를 유지하는 Set
	 *  3) TreeSet : 자동 정렬되는 Set
	 */

	
	public void method() { // 1. Set 기본
		
		// HashSet 객체 생성
		 // 일반적으로 업캐스팅을 사용하는 이유는 코드 수정을 최소화하기 위해서
		Set<String> set = new HashSet<>(); // TreeSet 과 LinkedHashSet 으로 바꿔가며 테스트
	
		// 1. boolean add (E e) : 추가
		set.add("네이버");
		set.add("카카오");
		set.add("라인");
		set.add("쿠팡");
		set.add("배달의민족");
		set.add("당근마켓");
		set.add("토스");
		set.add("직방");
		set.add("야놀자");
		
		System.out.println(set);
		
		// 중복 저장 x 확인
		
		set.add("배달의민족");
		set.add("배달의민족");
		set.add("배달의민족");
		set.add(null);	
		set.add(null);
		
		System.out.println(set);
		
		// TreeSet 은 null 저장 지원 안 함!
		 // 이유 : 자동 정렬 위해 내부적으로 compareTo() 라는 메소드 이용하는데,
		 // 이 과정에서 NullPointerException 이 발생한다.
	
		// 2. int size() : Set 에 저장된 객체 수 반환
		System.out.println("set의 size() : " + set.size());
		
		// 3. boolean remove (E e) :
		 // 전달받은 인자 e를 Set 에서 제거
		 // 제거 성공 true, 제거 실패 false	
		System.out.println(set.remove("배달의민족"));
		System.out.println(set);
		
		// 4. boolean contains(E e) :
		 // 전달받은 e 가 Set 에 있으면 true, 없으면 false
		System.out.println("쿠팡 있는지 검사 : " + set.contains("쿠팡"));
		System.out.println("삼성 있는지 검사 : " + set.contains("삼성"));
		
		// 5. void clear() : Set 내 내용 모두 삭제
		set.clear();
		
		// 6. boolean isEmpty() : 비어있으면 true, 아니면 false
		System.out.println(set.isEmpty());
		System.out.println(set);
		
	}
	
	public void method2() { // 2. Iterator 사용
		
		Set<String> set = new HashSet<>();
		
		set.add("몽쉘");
		set.add("초코파이");
		set.add("새콤달콤");
		set.add("포카칩");
		set.add("칙촉");
		
		// 1. Iterator (반복자)
		 // - 컬렉션 객체에 저장된 요소를 하나씩 순차 접근하는 객체
		
		System.out.println("[Iterator] 이용 방법");
		// Iterator set.iterator() : 현재 Set 을 순차접근할 수 있는 Iterator 객체 반환하는 메소드
		
		Iterator<String> it = set.iterator(); 
		// 타입은 위 Set 에서 정의한 것처럼 String 으로 제한
		// Iterator 타입의 객체를 반환해서 it 라는 변수에 담았다
		// 즉, it 에 [ "몽쉘", "초코파이", "새콤달콤", "포카칩", "칙촉"] 의 set 이 담긴 상태
		
		// boolean Iterator.hasNext(); 
		 // Iterator 가 제공하는 메소드 중 hasNext() 메소드
		 // 다음 순차접근할 요소가 있으면 true, 없으면 false 반환
		
		while(it.hasNext()) { // 다음 요소가 있으면 반복하고 없으면 멈추기 위해 while 문과 주로 사용
			// E Iterator.next() : 다음 요소를 꺼내와 반환
			
			// 위 까지는 단순히 있는지만 검사하는 형태이기 때문에 값을 출력할 수 있는 장치가 필요하다.
			 // E Iterator.next();  ->  다음 요소 꺼내와 반환
			String temp = it.next(); // ?
			System.out.println(temp);
		}
		
		System.out.println("================");
		System.out.println("List 로 변환");
		
		// Set 내 요소들을 List 생성하기
		 // 생성자 부분() 에 set 을 넣으면 끝
		List<String> list = new ArrayList<>(set);
		
		// 생성된 List 출력해보기
		for(int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		
		System.out.println("================");
		System.out.println("향상된 for문 이용");
		
		for(String snack : set) {
			System.out.println(snack);
		}
		
		
	}
	
	/**
	 * 직접 만든 클래스(Person)를 이용해 만든 객체를 Set 에 저장하기 위한 메소드
	 * 중복 제거 확인 
	 */
	public void method3() { // 3. 자체적으로 만든 객체로 Set 활용
		
		// *********************************************************************
		// Hash 라는 단어가 포함된 컬렉션 이용 시, 
		// HashCode(), equals() 오버라이딩 메소드가 필수적으로 진행되어야 함!
		// Hash 라는 단어가 포함된 컬렉션에 들어갈 '객체' 클래스에 오버라이딩한다.
		// *********************************************************************
		
		Person p1 = new Person("홍길동", 25, '남');
		Person p2 = new Person("홍길동", 25, '남');
		Person p3 = new Person("홍길동", 30, '남');
		Person p4 = new Person("김씨", 20, '여');
		
		// Set 객체 생성 후 p1 ~ p4 추가
		
		Set<Person> personSet = new HashSet<Person>();
		personSet.add(p1);
		personSet.add(p2);
		personSet.add(p3);
		personSet.add(p4);
		
		for(Person p : personSet) { // 잘 들어갔는지 확인
			System.out.println(p);
			
			// -> HashCode(), equals() 오버라이딩 하지 않았을 시 중복제거 되지 않음
			
		// 오버라이딩 후,
		// 같은 필드 값을 가진 객체는 해시코드 번호가 같다
			
			System.out.println("p1 :" + p1.hashCode());
			System.out.println("p2 :" + p2.hashCode());
			System.out.println("p3 :" + p3.hashCode());
			System.out.println("p$ :" + p4.hashCode());
			
		// A.equals(B) : 
			System.out.println(p1.equals(p2));
			System.out.println(p2.equals(p3));
		}
	}
	
	
	/**
	 * TreeSet 이용하여 로또번호 생성기 만들기
	 * -> 기본 오름차순 정렬
	 * 
	 * TreeSet 안에 저장되는 객체는 Comparable 인터페이스 상속 필수!
	 * -> 컬렉션에 저장될 수 있는 형태는 객체만!
	 * -> int 형은 객체타입이 아니기 때문에 Integer 라는 Wrapper 클래스 사용해서 저장해야 한다
	 * -> 즉. TreeSet<Integer> 형태를 취해야 하고, Integer 안에 Comparable 이 상속되어 있어야 한다
	 * -> 하지만 이미 상속되어 있기에 바로 사용 가능 (자동 정렬이 된다)
	 * 
	 */
	public void method4() { // 4. 로또 번호 생성
		// Integer 를 저장할 TreeSet 객체 생성
		Set<Integer> lotto = new TreeSet<Integer>();
		
		// 난수 생성 방법
		 // 방법 1. Math.random()
		 // 방법 2. Random.nextInt(10) : 0 ~ 9 범위 내 정수 반환
		
		// Random 객체 생성
		Random random = new Random();
		
		// lotto 저장된 값이 6개 미만이면 반복
		 // == 6개에서 멈춤
		while(lotto.size()<6) { // 현재 저장된 lotto 의 크기가 6 초과 시 멈춘다( 인덱스는 0부터 시작하므로)
			lotto.add(random.nextInt(45) + 1 );
		}
		System.out.println(lotto);
	}
	
	
	
}
