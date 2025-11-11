package test32;

public class SubKitten2 extends SuperCat2{
	String name;
	String age = "2";
	public SubKitten2(String n1 , String n2) {
		super(n1);
		this.name = n2;
		System.out.println("K cat " + "name" + name);
	}

}
