package test;

import java.util.Scanner;

public class test5 {

	public static void main(String[] args) {
		
		System.out.print("두개 정수 입력");
		Scanner s = new Scanner(System.in);
		
		int a = s.nextInt();
		int b = s.nextInt();
		
		int val = 0;
		
		if(a>b) {
			for(int i =b; i<=a; i++) {
				val += i;}
			System.out.printf("%d에서 %d까지의 합은 : %d", b, a, val);

		}else {
			for(int i=a; i<=b; i++) {
				val +=i;}
			System.out.printf("%d에서 %d까지의 합은 : %d", b, a, val);

				
				}
			}

		}

		


