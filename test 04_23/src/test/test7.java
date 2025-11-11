package test;

import java.util.Scanner;

public class test7 {

	public static void main(String[] args) {
		
		Scanner a = new Scanner(System.in);

		
		int i = 0;
		
		do {				
			System.out.printf("1.사각형 %n2.원 %n3.삼각형 %n4.종료 %n");
			System.out.print("메뉴를 선택하시오 : ");
			int n = a.nextInt();
			
            if (n > 4) {
            	System.out.println("잘못 선택하셨습니다 ");
            	continue;
            }
            else if (n <= 0) {
            	System.out.println("잘못 선택하셨습니다  ");
            	continue;
            }
            else if (n == 4) {
            	System.out.println("종료합니다.");
            	break;
            }else {
            	System.out.printf("%d번 메뉴를 선택하였습니다.%n",n );
            }
            i++;

		}
		while(i!=4);

		
		

	}

}
