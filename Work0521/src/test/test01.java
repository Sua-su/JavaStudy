package test;


import java.io.File;

public class test01 {
	public static void main(String[]args) {
		File finfo = new File("test01.txt");
		
		if (finfo.exists()) {
			System.out.println("이름" + finfo.getName());
			System.out.println("경로" + finfo.getAbsolutePath());
			System.out.println("쓰기 가능?" + finfo.canWrite());
			System.out.println("읽기 가능?" + finfo.canRead());
			System.out.println("크기" + finfo.length());
		}else {
			System.out.println("존재하지 않는 파일이다 ");
		}
		
	}

}
