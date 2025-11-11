package work01;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.util.Scanner;


public class Work04 {

	public static void main(String[] args) {
		
		File file = new File("test04");
		
		try {
			if(!file.exists())
				file.createNewFile();
			
			FileWriter fw = new FileWriter(file);
			Scanner input = new Scanner(System.in);
			
			boolean quit = false;
			while (!quit) {
				System.out.print("enter ID :");
				String userID = input.next();
				
				fw.write("ID : "+ userID + " ");
				System.out.print("name :");
				String userName = input.next();
				fw.write("name: " + userName + "\n");
				
				System.out.println("co Y|N");
				input = new Scanner(System.in);
				String str = input.nextLine();
				
				if (str.toUpperCase().equals("N"))
					quit = true;
			}
			fw.close();
			System.out.println("파일쓰기 완료");
			
		}catch(Exception e) {
			e.getMessage();
		}

	}

}
