package test;

import java.util.Scanner;

public class test4 {

    public static void main(String[] args) {
        
        Scanner a = new Scanner(System.in);
        System.out.print("정수 입력: ");
        int n = a.nextInt();

        int val = 0;
        
        int i = 1; 
        while (i <= n) {
            val += i;
            i++;
        }

        System.out.printf("1부터 %d까지의 합은 : %d", n, val);

    }
}