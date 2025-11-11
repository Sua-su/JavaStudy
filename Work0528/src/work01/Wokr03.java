package work01;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;

public class Wokr03 {

	public static void main(String[] args) {
		try {
			File file = new File("test03");
			
			if (!file.exists())
				file.createNewFile();
			FileWriter testW = new FileWriter(file);
			
			testW.write("Hello\n");
			testW.write("java");
			testW.close();
			System.out.println("작동 성공");
				
		}catch(Exception e ) {
			System.out.println(e);
		}

	}

}
