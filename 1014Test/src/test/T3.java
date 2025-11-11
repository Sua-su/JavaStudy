다음 프로그램의 실행결과를 답안에 적으시오(대소문자구분함)
class Car {
 public  int speed; 
    public  int mileage; 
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
 
 public int multiSpeed(int multi) {
  int result;
  result = speed * multi;
  return result;
 }
    
}

public class Wdb {
 public static void main(String[] args) {
  Car myCar = new Car();  
        myCar.setColor("YELLOW");
        myCar.mileage = 20;
        myCar.speed = 10; 
        System.out.println( myCar.mileage + "," + 
            myCar.speed + "," +
         myCar.multiSpeed(3));
  return;
 }
}





//20,10,30
