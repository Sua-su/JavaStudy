package a19;

import java.util.Scanner;

public class example {

	public static void main(String[] args) {
		
		Scanner a = new Scanner(System.in);
		System.err.print("높이 : ");
		
		int len = a.nextInt();

		
		for(int i = 0; i<len; i++) {
			if(i ==0 || i == len - 1) {
			for(int j = 0; j<len; j++) {
				System.out.print("*");
		}
			}
			else {
				for(int q = 0; q < (len); q++) {
					if(q ==0 || q == (len-1) || i == q) {
					
						System.out.print("*");}
						
					else 
						System.out.print(" ");
						
					}
				}
			System.out.println();

			}
		

		}
	}
	
	


	
