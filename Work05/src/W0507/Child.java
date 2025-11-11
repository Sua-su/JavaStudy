package W0507;

public class Child extends Parent{
	String name = "Hong";
	
	public void details() {
		super.details();
		System.out.println(name);
	}
	
	public void printDetails() {
		details();
		System.out.println("P :" + super.name);
		System.out.println("C : " + name
				);
		
	}
	

}

