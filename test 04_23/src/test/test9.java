package test;

public class test9 {

	public static void main(String[] args) {
		
		int sum = 0;
		
	       for (int i = 1; i <= 10; i++) {
	            if (i % 2 == 1) { 
	                System.out.print("<");
	                
	                for (int j = 1; j <= i; j++) {
	                    System.out.print("1");
	                    if (j != i) {
	                        System.out.print("+");
	                    }
	                }
	                
	                System.out.print(">");
	                
	                sum += i;
	                
	                if (i < 9) {
	                    System.out.print(" + ");
	                }
	            }
	        }
	      
			System.out.print("="+ sum);
		}

	}



