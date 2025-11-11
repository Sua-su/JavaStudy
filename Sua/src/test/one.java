package test;

class Car {
	 // 3개의 필드 선언
	 public int speed; // 속도
	 public int gear; // 주행거리
	 public String color; // 색상

	 // 3개의 메소드 선언 
	 public void setGear(int newGear) { // 기어 설정 메소드
	  gear = newGear;
	  System.out.print(gear);
	 }
	 public void speedUp(int increment) { // 속도 증가 메소드
	  speed += increment;
	  System.out.print(speed);
	 }
	 public void speedDown(int decrement) { // 속도 감소 메소드
	  speed -= decrement;
	  System.out.print(speed);
	 }
	}

	class SportsCar extends Car {  // Car를 상속받는다.
	 // 1개의 필드를 추가
	    boolean turbo; 
	 
	 // 1개의 메소드를 추가
	 public void setTurbo(boolean newValue) { // 터보 모드 설정 메소드
	  turbo = newValue;
	  System.out.print("0");
	 }
	}
	public class one {
	    public static void main(String[] args) {
	        SportsCar  c = new SportsCar();
	        c.color = "Red";  // 수퍼 클래스 필드 접근
	        c.setGear(3);  // 수퍼 클래스 메소드 호출
	        c.speedUp(100);  // 수퍼 클래스 메소드 호출
	        c.speedDown(30);  // 수퍼 클래스 메소드 호출
	        c.setTurbo(true);  // 자체 메소드 호출 
	    }
	}



