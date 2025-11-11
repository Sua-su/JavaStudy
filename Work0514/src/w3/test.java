package w3;

import java.util.*;

public class test {
	public static void main(String[]args) {
		
		Random random1 = new Random();
		System.out.println("rand val : " + random1.nextInt());
		Random random2 = new Random();
		for(int i=0; i<10; i++) {
			System.out.println(random2.nextInt(100) + "");
		}
	}
}

