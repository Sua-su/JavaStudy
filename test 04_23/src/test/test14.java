package test;

public class test14 {

	public static void main(String[] args) {
		
        for (int i = 0; i < 5; i++) {
            for (char a = (char)('A' + i); a <= (char)('J' + i); a++) {
                System.out.print(a);
            }
            System.out.println();
        }
    }
}
