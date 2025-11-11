package test32;

public class Polymorphism01 {
	public static void main(String[] area) {
		CalculateSquare myArea = new CalculateSquare();
		System.out.println("width :10, hight :5 CalculateSquare : " + myArea.square(10.1,5.1));
		System.out.println("width :10, hight :5 CalculateSquare : " + myArea.square(2.5,4.5));

	}
}

