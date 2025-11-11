package a19;

import java.util.Scanner;

public class example2 {

	public static void main(String[] args) {
		
		Scanner a = new Scanner(System.in);
		System.out.print("수 입력 : ");
		int b = a.nextInt();
		
		
		
		if(b % 2 == 0) {
			System.out.print(b + "은 짝수 ");
			
		}
		else {
			System.out.println(b + "은 홀수 ");
		}
	}

}
