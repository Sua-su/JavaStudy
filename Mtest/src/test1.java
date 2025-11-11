
public class test1 {

	public static void main(String[] args) {
		
		
/*		int[] a = {1,1,1,1,1,0,1,1,1,0,0,0,3,0,0,0,1,1,1,0,1,1,1,1,1,1,1};
		for(int i =0; i< 25; i++) {
			if(i%5 == 0 && i!=0) System.out.println();
			if(a[i] == 0) System.out.print(" ");
			else System.out.print("*");
			
			
		}
		*/
		
		int [][] a = {{0,1,1,1,0},
					  {0,0,1,0,0},
					  {1,0,1,0,1},
					  {0,0,1,0,0},
					  {0,1,0,1,0},
					  {1,1,0,1,1}};
		
		for(int i =0; i<5; i++) {
			for(int j = 0; j<5; j++) {
				switch(a[i][j]) {
				case 0: System.out.print(" ");break;
				case 1: System.out.print("*");break;
				}
			}
			System.out.println();
		}
	}
	

}
