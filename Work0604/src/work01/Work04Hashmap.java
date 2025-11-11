package work01;

import java.awt.RenderingHints.Key;
import java.util.HashMap;
import java.util.Iterator;

public class Work04Hashmap {

	public static void main(String[] args) {
		
		HashMap<Integer, String> cats = new HashMap<Integer, String>();
		
		cats.put(1, "1");
		cats.put(2, "2");
		System.out.println(cats);
		
		cats.put(3, "3");
		System.out.println(cats);
		
		cats.put(3, "4");
		System.out.println(cats);
		
		cats.remove(1);
		System.out.println(cats);
		
		System.out.println(cats.size());
		
		System.out.print("(Key,Value) = ");
		Iterator<Integer> keys = cats.keySet().iterator();
		while (keys.hasNext()) {
			int key = keys.next();
			System.out.print("(" + key +", "+ cats.get(key)+ ")");
		}

	}

}
