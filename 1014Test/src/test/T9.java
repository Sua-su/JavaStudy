다음 프로그램의 실행결과는?

class Animal {
 public Animal() {
  System.out.print("1");
 }
 
 public Animal(String msg) {
  System.out.print(msg+":");
 }
 
 
 public void sound() {
  System.out.print("2");
 }
}
class Dog extends Animal {
 public Dog() {
  super(); 
  System.out.print("4");
 }
 
 @Override
 public void sound() {
  super.sound();
  System.out.print("5");
 }
}

public class DogTest {
 public static void main(String[] args) {
  Animal animal1 = new Animal("9");
  animal1.sound();
  
 }
}


//9:2



