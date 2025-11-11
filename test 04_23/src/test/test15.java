package test;

public class test15 {

	public static void main(String[] args) {
		
        int a = 10;
        int b = 10;
        int c =0;
        
        boolean f = false;
        
        while (true) {
        	
        	if (a == -1) {
        		break;
        	}
        	if (a == c && !f) {
        		System.out.print(" ");
        		f = true;
        	}else {
        		System.out.print("*");
        	}
        	
        	if (b == c ) {
        		System.out.println();
        		a = a-1;
        		f = false;
        		c = 0;
        		
        	}else {
        		c++;
        	}
        }
        
        
        

	}

}
