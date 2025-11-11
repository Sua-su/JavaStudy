package work01;

import java.io.File;
import java.io.FileOutputStream;

public class Exapmple02 {

	public static void main(String[] args) {
		
	String str = "hello java" ;
	
	
	try {
		File file = new File("test01.txt");
		
		if (!file.exists())
			file.createNewFile();
		
		FileOutputStream fos = new FileOutputStream(file);
		
		byte[] b = str.getBytes();
		fos.write(b);
		fos.close();
		
		System.out.println("파일 쓰기 성공");
	}catch(Exception e ) {
		e.getMessage();
	}

	}

}
