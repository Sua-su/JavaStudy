package work0416;

public class Constructor01 {

	public static void main(String[] args) {
		System.out.println("===studentrecord===");
		Student stObj = new Student();
		
		stObj.insertRecord(1901153, "su");
		stObj.printInfo();
	}

}
