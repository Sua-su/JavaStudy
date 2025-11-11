package work04;

public class test2 {
	
	public static void sum() {
		int sum = 0;
		for (int i = 0; i <= 10; i++) {
			sum += i;
		}
		System.out.println(sum);
	}

	public static void main(String[] args) {
		System.out.print("1~10까지의 합계 :");
		sum();
		
	}

}
