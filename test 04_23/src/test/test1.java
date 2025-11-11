package test;

import java.util.Scanner;

public class test1 {

    public static void main(String[] args) { 
        
        System.out.print("두 수 입력: ");
        Scanner val = new Scanner(System.in);
        
        float a = val.nextFloat();
        float b = val.nextFloat();
        
        System.out.printf("%.1f + %.1f = %.1f%n", a, b, a + b);
        System.out.printf("%.1f - %.1f = %.1f%n", a, b, a - b);
        System.out.printf("%.1f * %.1f = %.1f%n", a, b, a * b);
        System.out.printf("%.1f / %.1f = %.1f%n", a, b, a / b);

    }
}