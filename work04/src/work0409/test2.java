package work0409;

import java.util.Scanner;

public class test2 {

	public static void main(String[] args) {
		
		double[][] mark = new double[2][3];
		Scanner a= new Scanner(System.in);
		
		for (int i=0; i< 2; i++) {
			System.out.println("학생번호" + (i+ 1));
			System.out.print("국어점수 : ");
			mark[i][0] = a.nextDouble();
			
			System.out.print("수학점수 : ");
			mark[i][1] = a.nextDouble();
			
			mark[i][2] = (mark[i][0] + mark[i][1])/2;
			
		}
		for (int i=0; i<2; i++) {
			System.out.println("학생번호" + (i+1));
			System.out.print("국어" + ":" + mark[i][0] + " ");
			System.out.print("수학" + ":" + mark[i][1] + " ");
			System.out.println("평균" + ":" + mark[i][2] + " ");

		}
	}

}
