package star;

import java.util.Scanner;

public class star2 {

	public static void main(String[] args) {
		
        Scanner a = new Scanner(System.in);
        System.out.print("정사각형 크기 입력 : ");
        int n = a.nextInt(); 
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");              }
            System.out.println();  


        }
	}
}
