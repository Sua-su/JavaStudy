package star;

import java.util.Scanner;
public class star3 {

	public static void main(String[] args) {
		
        Scanner a = new Scanner(System.in);
        System.out.print("정삼각형의 크기를 입력 : ");
        int n = a.nextInt();  

        for (int i = 1; i <= n; i++) {  
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");

            }

            for (int q = 1; q <= 2 * i - 1; q++) {
                System.out.print("*"); 
            }

            System.out.println();
        }
	}

}

