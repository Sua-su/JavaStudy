package teetst;

abstract class car{
	static int numberOfcars = 0;
	
	//추상 클래스 abstract method
	abstract void test();
	
	
	
	
	public car() {
		++numberOfcars;
		System.out.println("객체수" + numberOfcars);
	}
	
	//객체 소멸시 객체 수를 줄이기 위해서 finalize 메소드를 overriding
	@Override
	protected void finalize() throws Throwable {
		--numberOfcars;
		System.out.println("객체수" +numberOfcars);
	}
}


class test1 extends test{
	
	void test1()
}





public class T1 {
	
	public static void main(String args[]) {
		car c =new car();
		car[] cars = new car[100];
		for(int i = 0; i<100; i++) {
			cars[i] = new car();
			
		}
		System.out.println("객체를 101개 만들고 1초간 쉰다");
		try {
			Thread.sleep(1000);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		for(int i = 0; i< 100; i++) {
			cars[i] = null;
		}
		
		System.gc(); //가비지 컬렉터 강제 호출 
		
		System.out.println("객체 참조를 없애고 5초간 쉰다. 시작");
		
		try {
			Thread.sleep(5000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
//		for(int i = 0; i< 100; i++) {
//			cars[i] = new car();
//		}
		
	}

}
