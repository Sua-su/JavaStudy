package test;

// 홈네트워크의 공통 메소드를 위한 인터페이스 생


interface RemoteControl{
	void turnOn();
	void turnOff();
}

interface SoundControl{
	void soundOn();
	void soundOff();
}

class Mp3 implements RemoteControl, SoundControl {

	@Override
	public void soundOn() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void soundOff() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void turnOn() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void turnOff() {
		// TODO Auto-generated method stub
		
	}
	
}










// 추상클래스
abstract class re{
	public abstract void turnOn();
	
}

class Tv1 extends re{
	//부모 추상클래스에 있는 추상메소드를 반드시 implements해야 한다
	@Override
	public void turnOn() {
		// TODO Auto-generated method stub
		
	}
	
}


class Tv implements RemoteControl{

	@Override
	public void turnOn() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void turnOff() {
		// TODO Auto-generated method stub
		
	}
	
}


class Refri implements RemoteControl{

	@Override
	public void turnOn() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void turnOff() {
		// TODO Auto-generated method stub
		
	}
	
}


public class C1 {
	
	public static void main(String[] args ) {
		//TV와 냉장고 객체를 각각 만든다
		Tv obj1 = new Tv();
		Refri obj2 = new Refri();
		
		
		obj1.turnOn();
		obj2.turnOn();
		
		RemoteControl[] arrayHomeNetwork = new RemoteControl[9];
		
		arrayHomeNetwork[0] = obj1;
		arrayHomeNetwork[0] = obj2;
		
		for (int i = 0; i <2; i++) {
			arrayHomeNetwork[i].turnOn();
		}
		for (int i = 0; i <2; i++) {
			arrayHomeNetwork[i].turnOff();
		}

		obj1 = (Tv)arrayHomeNetwork[0];
		
		
		
		
		
	}

}


