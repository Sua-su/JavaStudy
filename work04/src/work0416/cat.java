package work0416;

public class cat {
	String breed;
	String color;
	cat() {
		System.out.println("calling cat() constrictor");
	}
	cat(String pBreed) {
		System.out.println("calling cat(..) constrictor");
		breed = pBreed;
	}
	void eat() {
		System.out.println("eat food");
	}
	void scratch() {
		System.out.println("scratch");
	}
	void meow() {
		System.out.println("meow mmou");
	}
}


