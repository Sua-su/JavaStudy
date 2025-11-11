package work01;


import java.io.File;
import java.io.FileReader;
import java.nio.Buffer;
import java.io.BufferedInputStream;
import java.io.BufferedReader;


public class Work09 {

	public static void main(String[] args) {
		try {
			File file = new File("test03");
			
			if(!file.exists())
				file.createNewFile();
			FileReader fis = new FileReader(file);
			BufferedReader br = new BufferedReader(fis);
			String str;
			
			while ((str = br.readLine()) != null) {
				System.out.println(str);
			}
			fis.close();
			System.out.println("\n읽어오기 성공 ");
		}catch(Exception e) {
			System.out.println(e);
		}

	}

}
