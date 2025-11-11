package work0416;

public class Example05 {

	public static void main(String[] args) {
		cat cat1 = new cat("1");
		cat cat2 = new cat("2");
		cat cat3 = new cat("3");
		cat3.breed = " 123";
		
		System.out.println("pongpong :" + cat1.breed);
		System.out.println("pongpongpong :" + cat2.breed);
		System.out.println("pongpongpongpong :" + cat3.breed);

		

	}

}
