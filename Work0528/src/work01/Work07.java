package work01;


import java.io.File;
import java.io.FileReader;

public class Work07 {

	public static void main(String[] args) {
		
		try {
			File file = new File("test01.txt");
			if( !file.exists())
				file.createNewFile();
			FileReader fis = new FileReader(file);
			int i = 0;
			
			while ((i = fis.read()) != -1) {
				System.out.print((char)i);
			}
			fis.close();
			System.out.println("\n읽어오기 성공");
		}catch (Exception e ) {
			System.out.println(e);
		}

	}

}
