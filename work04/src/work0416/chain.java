package work0416;

public class chain {
	String firstName;
	String country;
	int age;
	
	public chain() {
		this("su");
	}
	
	public chain(String mName) {
		this(mName,17);
		
	}
	public chain(String mName, int mAge) {
		this(mName,mAge,"japan");
	}
	public chain(String mName, int mAge, String mCountry) {
		firstName = mName;
		age = mAge;
		country = mCountry;
	}
	void printInfo() {
		System.out.println("name :" + firstName);
		System.out.println("country: " + country);
		System.out.println("age : " + age);
	}
}
