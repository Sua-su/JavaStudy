package work0416;

public class Student {
	int id;
	String name;
	
	Student() {
		System.out.println("calling constrictor studnet()");
	}
	
	void insertRecord(int parm1, String parm2) {
		id = parm1;
		name = parm2;
	}
	
	void printInfo() {
		System.out.println("id :" + id);
		System.out.println("name : "+ name);
	}

}
