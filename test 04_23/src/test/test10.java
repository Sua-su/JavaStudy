package test;

public class test10 {

    public static void main(String[] args) {

        int sum = 0;
        		
        for (int i = 1; i <= 10; i++) {
            if (i % 3 == 0) { 
            	if (sum > 0) {
                    System.out.print(" + ");
                }
                System.out.print("<");

                for (int j = 1; j <= i / 3; j++) {
                    System.out.print("3");
                    if (j < i / 3) { 
                        System.out.print("+");
                    }
                }

                System.out.print(">");

                sum += i; 
            }
        }

        System.out.print(" = " + sum); 
    }
}