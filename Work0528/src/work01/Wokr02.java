package work01;

import java.io.File;
import java.io.FileOutputStream;

public class Wokr02 {

	public static void main(String[] args) {
		
		File file = new File("test02");
		
		try {
			if (!file.exists())
				file.createNewFile();
			
			FileOutputStream fos = new FileOutputStream(file);
			
			for (int x = 2 ; x <=9; x++) {
				for (int y = 1; y<=9; y++) {
					String str = x + "X" + y + "=" + (x*y) + "\n";
					byte[] b = str.getBytes();
					fos.write(b);
				}
			}
			fos.close();
			System.out.println("동작 성공");
		}catch (Exception e ) {
			e.getMessage();
		}

	}

}
