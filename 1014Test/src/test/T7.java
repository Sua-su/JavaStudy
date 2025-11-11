다음 프로그램의 실행결과를 답안에 적으시오(대소문자구분함)
class Car {
 public int speed;
 public int mileage;
 private String color;

 public boolean isEqual(Car c) {
  if (c.speed == speed) {
   return true;
  }
  return false;
 }

}

public class Wdb {
 public static void main(String[] args) {
  Car myCar = new Car();
  myCar.mileage = 20;
  myCar.speed = 10;

  Car yourCar = new Car();
  yourCar.speed = 10;
  yourCar.mileage = 20;

  if (myCar.isEqual(yourCar)) {
   System.out.println("1");
  } else {
   System.out.println("2");
  }
  return;
 }
}


//1