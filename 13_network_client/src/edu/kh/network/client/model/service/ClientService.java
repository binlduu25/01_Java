package edu.kh.network.client.model.service;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClientService {

	public void clientStart() {
		
		/*
		1.서버의IP주소와서버가정한포트번호를매개변수로하여클라이언트용소켓객체생성
		2.서버와의입출력스트림오픈
		3.보조스트림을통해성능개선
		4.스트림을통해읽고쓰기
		5.통신종료
		*/
		
		// 1. 서버의 IP 주소와 서버가 정한 포트번호를 매개변수로 하여 클라이언트용 소켓 객체 생성
			
			// 현재 컴퓨터의 IP 를 얻어오는 방법
			// 방법 1-1. 
			 // String serverIP = InetAddress.getLocalHost().getHostAddress();
			// 방법 1-2. 127.0.0.1 - loop back IP (현재 컴퓨터의 IP를 나타냄)
			String serverIP = "127.0.0.1";
			
			// 지금은 동일 pc 에서 서버와 클라이언트를 진행하고 있기 때문에 현재 컴퓨터의 IP 가 필요하지만
			// 실제로 다른 pc 의 IP 주소를 얻어와야 할 땐 서버 컴퓨터의 IP 를 얻어와야 한다.
			
			// 포트 번호
			int port = 18500;
			
			// 클라이언트용 소켓 객체 생성
			Socket clientSocket = null;
			
			InputStream is = null;
			OutputStream os = null;
			
			BufferedReader br = null;
			PrintWriter pw = null;
			
		try {
			
				System.out.println("[Client]");
				clientSocket = new Socket(serverIP, port);
				// 서버의 IP, Port 를 통해 클라이언트 소켓 생성 시 해당 서버에 접속 요청
				// 해당 코드가 만들어질 때(= 클라이언트의 소켓이 만들어지는 시점부터) 서버에게 접속 요청을 하는 것임
				 // 이 코드가 거쳤을 때 서버의 클라이언트 응답이 수행될 것임
				
				if (clientSocket != null) { // clientSocket 이 null 이 아니다 = 서버와 연결에 성공했다.
					
					// 2. 서버와의 입출력 스트림 오픈
						
						is = clientSocket.getInputStream();
						os = clientSocket.getOutputStream();
						
					// 3. 보조스트림 통해 성능 개선
						
						br = new BufferedReader(new InputStreamReader(is));
						pw = new PrintWriter(os);
					
					// 4. 스트림을 통해서 읽고 쓰기
					 // 서버 -> 클라이언트에서 보낸 날짜메시지를 받아와 콘솔창에 '입력'
						
						String serverMessage = br.readLine();
						System.out.println(serverMessage);
						
					// 번외. 클라이언트 -> 서버로 메시지 전송	
						
						Scanner sc = new Scanner(System.in);
						
						System.out.print("서버로 전달할 메시지 : ");
						String str = sc.nextLine();
						
						// 메시지를 출력 스트림 이용하여 서버쪽으로 출력
						pw.println(str);
						pw.flush();
						
					}
					
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			
			// 5. 통신 종료
				
				try {
					
					if (br != null) br.close();
					if (pw != null) pw.close();
					
					if (clientSocket != null) clientSocket.close();
					
				} catch (Exception e) {
					e.printStackTrace();
				}
				
		}
	}
	
}
