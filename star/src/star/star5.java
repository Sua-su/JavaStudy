package star;

import java.util.Scanner;

public class star5 {

	public static void main(String[] args) {
		
        Scanner a = new Scanner(System.in);
        System.out.print("홀수 입력하시오 : ");
        int n = a.nextInt(); 
        if (n % 2 == 0) {
            System.out.println("홀수를 입력해주세요.");
            return;
        }

        for (int i = 0; i < n; i++) { 
            for (int j = 0; j < n; j++) { 
               
            	
                int p = i <= n / 2 ? n / 2 - i : i - n / 2;
                int p2 = j <= n / 2 ? n / 2 - j : j - n / 2;
                if (p2 + p <= n / 2) {
                   
                	
                    if (i == j || i + j == n - 1) {
                        System.out.print(" ");
                    } else {
                        System.out.print("*");
                    }
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); 
        }
    }
}

		
