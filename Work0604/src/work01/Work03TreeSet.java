package work01;

import java.util.TreeSet;
public class Work03TreeSet {

	public static void main(String[] args) {
		
		TreeSet<String> cats = new TreeSet<String>();
		
		cats.add("0");
		cats.add("1");
		System.out.println(cats);
		
		cats.add("2");
		System.out.println(cats);
		
		cats.remove("0");
		System.out.println(cats);
		System.out.println(cats.size());
		System.out.println(cats.contains("2"));
		System.out.println(cats.first());
		System.out.println(cats.last());
		

	}

}
