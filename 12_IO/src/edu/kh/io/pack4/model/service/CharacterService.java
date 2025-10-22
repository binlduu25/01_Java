package edu.kh.io.pack4.model.service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class CharacterService {
	
	// 2바이트 문자 단위로 입/출력하는 스트림
	 // 최상위 클래스
	 // Reader(입력) / Writer(출력) 
	
	// 문자만 작성된 파일, 채팅, 인터넷 요청 시 데이터 전달
	
	/**
	 * 문자 기반 파일 입력
	 * + 보조스트림 사용
	 */
	public void fileInput() {
		
		// 스트림 참조변수 선언
		
		FileReader fr = null;
		BufferedReader br = null;

		try {
			
			// 문자 기반 스트림 생성
			fr = new FileReader("/io_test/20251021/노래가사_복사용.txt");
			br = new BufferedReader(fr);
			
			String line = null; // 한 줄을 읽어와 저장할 변수
			
			while(true) {
				
				line = br.readLine();
				// readLine은 String 반환
				// BufferedReader.readLine() 은 '한 줄씩' 문자열을 읽는 역할(줄 단위)
				// 개행문자가 나올 때까지 문자열을 읽음
				// 더 이상 읽어올 줄이 없을 때 null 이 나올 것
				if (line == null) break; // 중괄호 생략
				System.out.println(line);
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally { 
			
			try { if(br != null) br.close();
				
			} catch (Exception e) {
				e.printStackTrace();
				}
			
		}
		
	}
	
	/**
	 * 문자 기반 파일 출력
	 * + 보조스트림 사용
	 */
	public void fileOutput() {
	
		FileWriter fw = null;
		BufferedWriter bw = null;
		
		try {
			
			StringBuilder sb = new StringBuilder();
			sb.append("문자열 출력\n");
			sb.append("문자열 출력 라라\n");
			sb.append("문자열 출력 로로\n");
			
			fw = new FileWriter("/io_test/20251021/문자열출력 테스트.txt");
			bw = new BufferedWriter(fw);
			
			bw.write(sb.toString()); // sb에 저장된 내용을 연결된 파일에 출력(쓰기)
			bw.flush();
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally { 
			try { if( bw != null ) bw.close();
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		
	}
	

}
