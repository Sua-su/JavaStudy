package work0409;

public class test {

	public static void main(String[] args) {
		
		String s1 = new String("java");
		String s2 = new String("java");
		String s3 = s1;
				
		if (s1 == s2) System.out.println("s1 == s2");
		else System.out.println("s1 != s2");
		
		if (s1 == s3) System.out.println("s1 == s3");
		else System.out.println("s1 != s3");
		
		if (s1.equals(s2)) System.out.println("s1 == s2");
		else System.out.println("s1 != s2");
	}	

}
