package work04;

import java.util.Scanner;

public class worktest {
		public static void M(int num) {
			if (num%2==0) System.out.println("짝수 ");
			else System.out.println("홀수 ");

		
		}
		
		public static void main(String[]args) {
			int num;
			try (Scanner s = new Scanner(System.in)) {
				num = s.nextInt();
				M(num);
				num = s.nextInt();
				M(num);
				num = s.nextInt();
				M(num);
				num = s.nextInt();
			}
			
		}

		

	}

