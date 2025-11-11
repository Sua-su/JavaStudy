package test;

class Car {
 public int speed;
 public int mileage;
 private String color;

 public String getColor() {
  return color;
 }

 public void setColor(String color) {
  this.color = color;
 }

 public int getSpeed() {
  return speed;
 }

 public int getMileage() {
  return mileage;
 }

 public void print(int speed) {
  int result = mileage * speed;
  this.speed = speed + result;
  return;
 }

 public String test(Car car) {
  car.print(2);
  this.speed = car.getSpeed();
  return car.getColor() + this.color;
 }

}

public class T1 {
 public static void main(String[] args) {
  Car myCar = new Car();
  myCar.setColor("YELLOW");
  myCar.mileage = 20;
  myCar.speed = 10;
  myCar.print(50);

  Car yourCar = new Car();
  yourCar.speed = 2;
  yourCar.setColor("yellow");
  yourCar.mileage = 15;

  System.out.println(yourCar.test(myCar));
  return;
 }
}


//YELLOWyellow







