package test;

import java.util.Scanner;

public class test6 {

	public static void main(String[] args) {

		Scanner a = new Scanner(System.in);

		

		double avg = 0.00;
		int count = 0;
		int sum = 0;
		
		while(true) {
			System.out.print("점수를 입력 <종료:-1>: ");
			int n = a.nextInt();
						
			avg = (double)sum/ count;

			if (n < 0){
				System.out.printf("총점 = %d, 입력횟수 : %d, 평균 : %.2f ",sum ,count, avg);
			
			break;}
			count++;
			sum += n;

	

		}
			
		}
}

	

