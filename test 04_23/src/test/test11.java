package test;

import java.util.Scanner;

public class test11 {

	public static void main(String[] args) {
		
        Scanner a = new Scanner(System.in);
        
        
        int n = 0;

        while (true) {
            System.out.print("별 숫자 입력: ");
            n = a.nextInt();

            if (n > 0) {
                break;
            } else {
                System.out.println("다시 입력:");
            }
        }

        System.out.print("별 " + n + "개 : ");

        if (n <= 50) {
            for (int i = 0; i < n; i++) {
                System.out.print("*");
            }
        } else {
            for (int i = 0; i < 50; i++) {
                System.out.print("*");
            }
            System.out.print("...");
            System.out.print(" * x" + (n-50));
        }
	}
}
