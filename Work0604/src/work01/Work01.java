package work01;

import java.util.Vector;

public class Work01 {

	public static void main(String[] args) {
		
		Vector<String> cats = new Vector<String>();
		
		cats.add("1");
		cats.add("2");
		System.out.println(cats);
		
		cats.add(0, "3");
		System.out.println(cats);
		
		cats.remove(1);
		System.out.println(cats);
		cats.removeFirst();
		System.out.println(cats);
		System.out.println(cats.size());
		System.out.println(cats.get(0));
		System.out.println(cats.contains("2"));
		System.out.println(cats.indexOf("2"));
	}

}
