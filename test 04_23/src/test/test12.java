package test;

import java.util.Scanner;

public class test12 {

	public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        
        
        int count = 0;
        int Count = 0;
        int countSum = 0;
        int n;

        System.out.print("정수 입력(<종료 -1>) : ");
        
        while (true) {
            n = a.nextInt();

            if (n == -1) {
                break;
            }
            
            if (n % 2 == 0) {
                count++;
            } else {
                Count++;
            }

            countSum++;
        }
        
        System.out.printf("짝수 : %d개, 홀수 : %d개, 전체 : %d개 입력", count,Count,countSum);
	}
	
}

	


