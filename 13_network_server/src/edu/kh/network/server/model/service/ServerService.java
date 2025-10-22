package edu.kh.network.server.model.service;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ServerService {

	// TCP Socket 프로그래밍
	 // - TCP 는 신뢰성 있는 연결을 보장한다.
	 // 소켓은 이 연결의 끝점 역할을 하며, 데이터의 송수신 통로가 됨
	 // 즉, TCP 통신 = 통신 간 연결 + 데이터 주고받기
	
	/*
	 * TCP
	 * - 서버, 클라이언트간 1:1 소켓통신 (연결 지향적 프로토콜)
	 * - 서버가 먼저 실행되어 있는 상태에서
	 *   클라이언트가 연결해야 함.
	 *  
	 *  
	 * - 데이터 전송 순서가 보장되고,
	 *   수신 여부를 판단하여 오류 발생 시 재전송함.
	 *  
	 *  
	 * * java.net 패키지에서 제공하는
	 *   Socket, ServerSocket 클래스를 사용해야함.
	 *  
	 *   Socket
	 * - 프로세스의 양 끝단(프로세스간의 통신을 담당)
	 * - Input/OutputStream 보유하고 있음.
	 *
	 *
	 *   ServerSocket
	 * - 포트와 연결되어 외부 요청을 기다리는 객체
	 * - 클라이언트의 연결 요청이 들어오면
	 *   클라이언트의 소켓을 얻어와 연결하게 된다.
	 *
	 * - 하나의 포트에는 하나의 ServerSocket만 연결 가능
	 * */
	
	public void serverStart() {
		
		/* 서버 설정 순서
		 
		1.서버의포트번호정함
		2.서버용소켓객체생성
		3.클라이언트쪽에서접속요청이오길기다림
		4.접속요청이오면요청수락후해당클라이언트에대한소켓객체생성
		5.연결된클라이언트와입출력스트림생성
		6.보조스트림을통해성능개선
		7.스트림을통해읽고쓰기
		8.통신종료
		*/
		
		// 1. 서버의 포트번호 설정
		
			int port = 18500;
			// 포트는 0 ~ 65535 사이 숫자 지정 가능
			 // 단, 1023번 이하는 이미 사용 중인 경우가 많으니 사용 지양
			
			// 소켓용 참조변수 선언
			ServerSocket serverSocket = null;
			Socket clientSocket = null;
			
			// 입출력용 참조변수 선언
			InputStream is = null; // 바이트 기반 스트림의 최상위 부모 클래스
			OutputStream os = null;
			
			// 보조스트림 참조변수 선언 (입력)
			BufferedReader br = null;
			
			// 문자기반 보조스트림 (출력)
			 // 파일, 콘솔, 네트워크 소켓 등 다양한 출력 스트림에서 데이터를 쉽게 출력 가능
			PrintWriter pw = null;
			
			try {
				
				// 2. 서버용 소켓 객체 생성
					serverSocket = new ServerSocket(port); // 18500이라는 포트 번호를 가진 소켓이 생성됨
				
				// 3. 클라이언트에서 접속 요청 오길 기다림
				
				// 4. 접속 요청이 올 시 요청 수락 후 해당 클라이언트에 대한 소켓 객체 생성
					System.out.println("[Server]");
					System.out.println("클라이언트의 요청을 기다리고 있습니다...");
					
				// 클라이언트의 요청이 오고 요청이 올 때까지 대기함
				 // 수락 시, 클라이언트의 소켓을 전달 받음
					clientSocket = serverSocket.accept(); 
					System.out.println("[클라이언트 접속 성공]");
					
				// 5. 연결된 클라이언트와 입출력 스트림 생성
				 // 클라이언트가 서버로 요청 시 소켓을 전달
				 // 소켓에 입/출력 시스템이 담겨 있음
					is = clientSocket.getInputStream();
					os = clientSocket.getOutputStream();
					
				// 6. 보조 스트림을 통한 성능 개선
					br = new BufferedReader(new InputStreamReader(is));
					 // -> 문자 기반 BufferedReader 와 바이트 기반 InputStream 을 연결할 수 있도록 InputStreamReader 함께 사용
					
					pw = new PrintWriter(os);
					
				// 7. 스트림을 통한 읽고 쓰기
				 // 서버 -> 클라이언트로 메시지 전송
				 // 2025년 10월 22일 10:39:30 [서버 접속 성공]
					Date now = new Date(); // java.util.Date : 자바에서 현재 시간을 나타내는 객체
					
					// 날짜 형식 변환(보기 쉽게)
					 // SimpleDateFormat 
					SimpleDateFormat sdf = new SimpleDateFormat("yyyy년 MM월 dd일 HH:mm:ss");
					
					String str = sdf.format(now) + "[서버 접속 성공]";
					
					// PrintWriter.println(문자열)
					 // 주어진 데이터를 문자형태로 출력하고, 출력 후 줄바꿈 추가
					pw.println(str); // 서버 -> 클라이언트로 데이터 출력(전송)
					pw.flush(); // 남은 스트림 내용 밀어냄
					
					
				// 번외. 클라이언트에서 입력한 내용을 서버에서 출력(메시지 전달 받기)
					
					String clientMessage = br.readLine(); // String 형 메시지에 받아온 메시지를 저장
					
					// 서버의 콘솔창에 클라이언트가 보낸 메시지와 IP 를 출력
					
					String clientIP = clientSocket.getInetAddress().getHostAddress();
					// getInetAddress() : 클라이언트에 대한 IP 주소 정보를 포함한 InetAddress 객체 반환
					// getHostAddress() : InetAddress 객체에서 IP 주소를 문자열 형식으로 반환
					
					System.out.println(clientIP + "가 보낸 메시지 : " + clientMessage);
					
					
					
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				
				// 8. 통신 종료
				
					try {
						
						// 스트림 및 소켓 닫기
						if (br != null) br.close();
						if (pw != null) pw.close();
						
						if (serverSocket != null) serverSocket.close();
						if (clientSocket != null) clientSocket.close();
						
					} catch (Exception e) {
						e.printStackTrace();
					}
				
			}
		
	}
	
}
