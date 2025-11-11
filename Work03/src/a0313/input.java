package a0313;

import java.util.Scanner;

public class input {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("당신의 이름을 입력하시오 :");
		String userName = input.next();
		
		System.out.print("연락처를 입력하시오 : ");
		int userMobile = input.nextInt();
		
		String a = "welcome to shopping mall";
		String b = " wellcome to book market";
		
		System.out.println("****************************");
		System.out.println("\t"+ a);
		System.out.println("\t" + b);
		System.out.println("****************************");
		
		System.out.println("1.고객 정보 확인하기 \t4. 바구니 정보 확인");
		System.out.println("2.장바구니 상품 목록 보기 \5. 장바구니 항목 수량 줄이기");
		System.out.println("3.장바구니 비우기 \t4. 장바구니 항목 삭");
		System.out.println("7.영수증 표기하기 \t8. exit");
		System.out.println("****************************");
		
		System.out.print("메뉴 번호 선택하세요 : ");
		int n = input.nextInt();
		System.out.println(n + "번을 선택했습니다.");
		

	}

}
