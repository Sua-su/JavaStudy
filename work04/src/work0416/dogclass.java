package work0416;

public class dogclass {

	public static void main(String[] args) {
		Dog obj = new Dog();
		
		obj.breed = "pome";
		obj.color = "red";
		
		System.out.println("breed : " + obj.breed);
		System.out.println("color : " + obj.color);
		obj.bowwow();
		obj.age = 10;
		System.out.println("dog age : " + obj.age);
		obj.run();
		
		obj.name = "123";
		System.out.println("dog name : " + obj.name);
		obj.sleep();

	}

}
