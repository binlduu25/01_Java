package edu.kh.io.pack2.model.service;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class ByteService {

	
	/*
	 * 스트림(Stream) : 데이터가 이동하는 통로, 기본적으로 한 방향으로 흐름
	 * 
	 * 바이트(Byte) 기반 스트림
	 * - 1바이트 단위로 데이터를 입/출력하는 스트림
	 * - 최상위 클래스 : InputStream, OutputStream
	 * - 문자열, 이미지, 영상, 오디오, pdf 등 모든 것을 입/출력할 수 있음
	 * - 다만 통로가 좁다보니 속도가 느리고, 1바이트 초과인 문자 같은 경우 깨질 우려가 있음
 	 */
	
	/**
	 * 바이트 기반 스트림을 이용한 파일 출력 + 데이터 출력
	 */
	public void fileByteOutput() {
		
		// FileOutputStream 의 참조변수 선언(OutputStream 의 상속받은 자식 클래스)
		FileOutputStream fos = null; // 무조건 예외처리를 해줘야 함
		try {
			// FileNotFoundException : 경로 상 파일을 찾을 수 없음
			 // IOException 의 자식임
			
			// new FileOutputStream("경로") :
			 // -> 경로에 작성된 파일과 연결된 파일 출력 스트림 객체 생성
			 // -> 출력스트림에 연결된 파일이 존재하지 않으면 자동 생성
			 // 단, 폴더는 생성하지 않음
			 // 기존 파일이 존재하면 내용을 덮어씀
			fos = new FileOutputStream("/io_test/20251021/바이트기반_테스트.txt");
			
			// String의 불변성 문제를 해결한 객체
			// StringBuilder(비동기)/StringBuffer(동기)
			
			StringBuilder sb = new StringBuilder();
			sb.append("Hello World!!\n");
			sb.append("123456\n");
			sb.append("!@#%#^^%$^\n");
			sb.append("한글테스트 가나다라마바사\n"); // 한글은 깨진다 
			
			// 이상의 StringBuilder 로 생성된 텍스트를 fos 로 내보낸 텍스트 파일에 담는 방법
				
			// 출력 방법 1 : 한 글자씩 파일로 출력
			 	
				// StringBuilder -> String 변환 -> charAt() -> char 변환
					String content = sb.toString(); // StringBuilder 를 String 형태로 변환해 content 라는 변수에 대입
					
				   /* 방법1. 
					*  for(int i = 0; i < content.length(); i++) {
					* 
					*	char ch = content.charAt(i);
					*	fos.write(ch);
					}*/
					
			// 출력 방법 2 : String 을 byte[] 변환 후 출력
					
					// 속도 측정 위한 수행시간 확인
					 // 1) 수행 이전 
					 long startTime = System.nanoTime();
					 // system.nanoTime() : 1970.01.01 오전 09:00:00 부터 현재 시간까지의 차이를 ns(nano second)로 반환
					  // 1 ms = 1/1000 초
					  // 1 us = 1/1000 ms
					  // 1 ns = 1/1000 us
					
					fos.write(content.getBytes()); 
					// byte [] 로 만들어 변환하고 내부적으로 문자 인코딩을 적용해 한글도 깨지지 않고 출력됨.
				
					 // 2) 수행 이후 
					 long endTime = System.nanoTime();
					 System.out.println("[수행시간] : " + (endTime - startTime) + "ns");
					 
					
				fos.flush(); 
				// 통로(스트림)에 남은 데이터가 있다면 한번에 밀어내는 일을 함
				// FileOutputStream 에서 flush() 는 선택 사항이지만 무조건 쓰는 게 좋다
				
				System.out.println("출력 완료!");
			
		} catch (IOException e) {
			e.printStackTrace();
		} finally { // try 에서 예외가 발생 여부에 상관없이 무조건 수행되는 코드 구간
			// 사용 완료한 스트림을 제거하는 코드 구간
			// (닫기, 메모리 반환, 메모리 누수 방지)
			
			try {
				if(fos != null) {fos.close();} 
				// fos 가 열려있다면 닫아야 하기 떼문에 if 문으로 하며, 
				// fos.close() 자체가 IOException 예외를 발생시키기 때문에 이 if 문을 try-catch 로 잡아주어야 한다
			} catch(IOException e) {
				e.printStackTrace();
			}
			
		}
		
	}
	
	/**
	 * 버퍼를 이용한 파일 출력
	 * + BufferedOutputStream 보조스트림 이용
	 */
	public void bufferedFileByteOutput() {
		
		// 버퍼(Buffer)란?
		 // 데이터를 모아두는 공간, 마치 바구니 같은 메모리 공간
		 // BufferedOutputStream : 출력용 보조 스트림(바이트)
		 // BufferedInputStream : 입력용 보조 스트림(바이트)
		
		// 버퍼를 이용하는 이유
		 // FileOutputStream 은 1바이트씩 데이터를 입출력하기 때문에 통로가 좁아 속도가 느림
		 // 보조스트림 이용 시 버퍼에 입출력할 내용을 모아 한번에 입출력
		 // -> 기반 스트림(FileOutputStream) 을 이용하는 횟수, 시간 감소 -> 효율 향상
		
		FileOutputStream fos = null; // 기반스트림 참조변수 선언
		BufferedOutputStream bos = null; // 보조스트림 참조변수 선언
		
		try {
			
			fos = new FileOutputStream("/io_test/20251021/바이트기반_테스트_buffered.txt");
			bos = new BufferedOutputStream(fos); // 기반 스트림 fos 를 이용하여 보조스트림 bos 생성
			
			StringBuilder sb = new StringBuilder();
			sb.append("Hello World!!\n");
			sb.append("123456\n");
			sb.append("!@#%#^^%$^\n");
			sb.append("한글테스트 가나다라마바사\n");
			
				String content = sb.toString(); 
					 
					long startTime = System.nanoTime();
					
				bos.write(content.getBytes()); // fos 가 아닌 bos
				
					long endTime = System.nanoTime();
				
					System.out.println("[수행시간] : " + (endTime - startTime) + "ns"); 
					
				bos.flush(); 
				// BufferedOutputStream 사용 시 flush() 가 필수로 작성되어야 한다.
				// 단, close() 시 버퍼에 있는 내용 모두 밀어내고 close 하기 때문에 close 가 있다면 flush 는 선택 사항이다.
				// 하지만 권장되긴 함
				
				System.out.println("출력 완료!");
			
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			
			try { // if 문 작성 시 null 이 아닐 때를 조건으로 두는 이유는
				  // Stream 객체 생성 시 close() 구간에서 NullPointerException 발생 우려가 있다. 즉 예외처리
				if(bos != null) {bos.close();} // 보조스트림(bos) close 시 fos 도 같이 close 되기 때문에 fos 는 따로 close 할 필요가 없다
 				}
			catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		
		
		
		
		
	}
	
	/**
	 * 바이트 기반 파일 입력
	 * - 외부 파일의 내용을 자바프로그램 내부로 읽어오기
	 */
	public void fileByteInput() {
		
		// 파일 입력용 바이트 기반 스트림 선언
		FileInputStream fis = null;
		
		try {
			
			fis = new FileInputStream("/io_test/20251021/노래가사.txt");
			// FileInputStream 이용 시 해당 경로에 반드시 파일이 존재하여야 함
			
			// 입력 방법 1. 파일 내부 내용을 1바이트씩 끊어서 가져오기
			 // -> 2바이트 범주의 글자(한글 등)는 깨질 것
			
					/* 방법 1 시작
					int value = 0; // 읽어온 바이트값을 저장할 변수 초기화
					// byte 는 정수형이지만 잘 사용하지 않기 때문에 int 로 변환해서 사용
					
					StringBuilder sb = new StringBuilder();
					while(true) { // 읽어올 내용의 길이를 알 수 없기 때문에 while 사용
						
						value = fis.read(); 
						// 1바이트씩 읽어와서 value 라는 변수에 대입
						// 단, 더 이상 읽어올 값이 없으면 -1 반환한다.
						
						if(value == -1) break; // 중괄호 생략
						
						sb.append( (char)value );
						// char 로 강제형변환 후 문자 형태로 sb에 추가
					}
					
					System.out.println(sb.toString()); // sb 에 쌓인 내용을 String 으로 변환하여 콘솔에 출력
					
					// 입력에는 flush 필요 없다
					// flush 는 출력스트림에만 관련된 동작
					*/ // 방법 2 종료
			
			// 입력 방법 2. 파일에 저장된 모든 byte 값을 모두 읽어 byte [] 형태로 반환 받기
			 
			 byte [] bytes = fis.readAllBytes(); 
			 // -> byte [] 배열을 이용해 String 객체 생성
			 String content = new String(bytes); 
			 // String 을 클래스처럼 이용해 new 연산자로 생성 후 전달인자를 bytes 전달하여 content 에 대입
			 
			 System.out.println(content);
			
			 // 입력 시 속도체크 역시 할 수 있으나 차이가 미미함
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally { // 사용 완료된 Stream 닫아 메모리 반환
			
			try {
				if(fis != null) fis.close(); // if 문 중괄호 생략
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		
	}
	
	/**
	 * BufferedInputStream 보조스트림을 이용한 성능 향상
	 * InputStream 의 경우 외부 파일의 데이터를 읽어올 때 사용
	 * 다만, 읽어오는 파일 데이터의 크기가 크지 않으면 보조스트림의 성능 이점이 미미함
	 */
	public void bufferedFileByteInput() {
		
		
		FileInputStream fis = null; // 파일 입력용 바이트 기반 스트림 선언
		BufferedInputStream bis = null; // 파일 입력용 바이트 보조 스트림 선언
		
		try {
			
			// 기반 스트림 생성
			fis = new FileInputStream("/io_test/20251021/노래가사.txt");
			
			// 보조 스트림 생성
			bis = new BufferedInputStream(fis);
			
			byte [] bytes = bis.readAllBytes(); 
			String content = new String(bytes);
			System.out.println(content);
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if(bis != null) bis.close();
				// 보조 스트림만 close 해도 fis 역시 닫힌다.
			}catch (Exception e) {
				e.printStackTrace();
			}
		}
		
	}
	
	/** 파일 복사
	 *
	 * 파일 경로를 입력받아
	 * 지정된 파일과 같은 경로에 복사된 파일 출력하기
	 *
	 * [실행화면]
	 * 파일 경로 입력 : /io_test/20251021/노래가사.txt
	 * 복사 완료 : /io_test/20251021/노래가사_copy.txt
	 *
	 * 1) 입력된 경로에 파일이 있는지 검사
	 * 2) 있으면 파일 내용을 모두 읽어오기 : FileInputStream + BufferedInputStream
	 * 3) 읽어온 내용을 같은 경로 위치에 "파일명_copy.확장자" 이름으로 출력
	 *    : FileOutputStream + BufferedOutputStream
	 *   
	 * + Scanner 대신 BufferedReader(문자열 입력용 스트림) 이용
	 * -> BufferedReader는 보조스트림으로 단독사용 불가능!
	 * -> BufferedReader 생성 시 보조스트림인 InputStreamReader -> InputStream가 기반
	 *
	 */
	public void fileCopy() {
		
		// 총 5개의 참조변수 선언이 필요하다
		
		BufferedReader br = null; // 문자열 입력용 스트림(Scanner 대신 사용)
		
		FileInputStream fis = null;  // 파일 입력 기반 스트림
		BufferedInputStream bis = null; // 파일 입력 보조 스트림
		
		FileOutputStream fos = null; // 파일 출력 기반 스트림
		BufferedOutputStream bos = null; // 파일 출력 보조 스트림
		
		// try - catch
		
		try {
			
			br = new BufferedReader(new InputStreamReader(System.in));
			// 먼저 br 에 new 연산자를 통해 생성
			// 키보드로 입력을 받기 위한 스트림 객체를 생성함(Scanner 처럼)
			
			// 경로 입력 받기
			System.out.print("파일 경로 입력 : ");
			String target = br.readLine(); 
			// 입력된 한 줄을 읽어온다
			// 입력된 경로를 추후 사용해야 하기에 target 이라는 변수를 만들어 담아 둔다.
			
			// 해당 경로에 파일이 존재하는지 확인
			File file = new File(target); // File 클래스 이용하여 객체 생성 후 target 을 전달하여 경로와 연결된 file 객체 생성
			if( !file.exists() ) { // 해당 경로에 파일이 존재하지 '않을' 때 if 문 안쪽 코드 진입
				System.out.println("[해당 경로에 파일이 존재하지 않습니다.]");
				return; // 파일이 존재하지 않으면 if 문 아래 코드에 도달해서 안 되기 때문에 return 을 이용해 메소드 종료
			}
			
			// 해당 경로에 파일이 존재할 때
			 // target 이 가리키는 파일을 입력받을 수 있도록 입력용 스트림 생성
			fis = new FileInputStream(target);
			bis = new BufferedInputStream(fis);
			
			// 입력용 스트림을 이용해 target 파일의 내용 입력받기
			byte [] bytes = bis.readAllBytes();
			
			// ============= 입력 끝 =============
			
			// 출력할 파일의 경로 "+ _copy"가 붙은 파일 이름을 생성해야 한다.
			 // target : /io_test/20251021/노래가사_복사용.txt
			 // copy : /io_test/20251021/노래가사_복사용_copy.txt
			
			StringBuilder sb = new StringBuilder();
			sb.append(target); // 이 상태에서 sb 는 "/io_test/20251021/노래가사_복사용.txt"
			
			// 모든 문자열에는 인덱스 번호가 있다.
			// 확장자 앞의 "." 을 찾는다.
			// int String.lastIndexOf("문자열")
			 // -> 전달인자 문자열에서 '마지막'으로 등장하는 인덱스를 찾아 int 값으로 반환, 찾지 못하면 -1 반환
			int insertPoint = target.lastIndexOf("."); // insertPoint 에 "." 의 위치에 해당하는 index 번호에 대한 int 형 변수 대입			
			
			sb.insert(insertPoint, "_copy"); // "." 의 위치(22번) 인덱스 자리에 "_copy"를 넣겠다.
			
			// 해당 시점에서 sb 는 "/io_test/20251021/노래가사_복사용_copy.txt"
			
			// 이제 출력용 스트림 생성
			
			fos = new FileOutputStream(sb.toString()); // sb 에 지정된 경로를 fos 로 파일 생성
			bos = new BufferedOutputStream(fos);
			
			// 원본에서 읽어온 내용 bytes 를 bos 를 이용해 출력(쓰기)
			bos.write(bytes);
		
			// 스트림에 있는 데이터 모두 밀어내기
			bos.flush(); 
			
			System.out.println("복사 완료 : " + sb.toString());
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			
			try {
				
				// 각각의 스트림 경로 닫기, 메모리 모두 반환
				if( br != null) br.close();
				if( bis != null) bis.close();
				if( bos != null) bos.close();
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		
	}
}
