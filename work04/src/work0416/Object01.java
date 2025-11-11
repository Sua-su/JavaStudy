package work0416;

public class Object01 {

	public static void main(String[] args) {
		Student stObj1 = new Student();
		
		stObj1.id = 1901153;
		stObj1.name = "su";
		stObj1.printInfo();
		
		Student stObj2 = new Student();
		stObj2.insertRecord(1901153, "su");
		stObj2.printInfo();

	}

}
