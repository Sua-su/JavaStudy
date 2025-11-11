package test;

import java.util.Scanner;

public class test13 {

	public static void main(String[] args) {
		
        Scanner a = new Scanner(System.in);
        
        System.out.print("두자리 정수를 입력 : ");
        int n = a.nextInt();

        while (n > 0) {
            System.out.print(n + " ");

            int Rsum = (n / 10) + (n % 10);

            
            n = n - Rsum;
        }

        System.out.println();

	}

}
