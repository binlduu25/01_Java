package edu.kh.ex2.run;

import edu.kh.poly.ex2.model.service.Calculator;
import edu.kh.poly.ex2.model.service.SJHCalculator;

public class AbstractRun {

	public static void main(String[] args) {
		
        // new AbstractService().ex1();
    
        
        // Calculator cal = new Calculator(); \
         // interface 인 Calculator 는 그 자체로 사용할 수는 없지만
         // 자식 객체인 SJHCalculator 를 통해 참조변수로 사용 가능하다.
        
        Calculator cal2 = new SJHCalculator(); 
        
        System.out.println("합 : " + cal2.plus(5, 5));
        System.out.println("차 : " + cal2.minus(5, 5));
        System.out.println("곱 : " + cal2.multiple(5, 5));
        System.out.println("몫 : " + cal2.divide(5, 5));
		
		
		
	}
	
}
