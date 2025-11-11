다음 프로그램의 실행결과는?

class Animal {
 public Animal() {
  System.out.print("Animal 생성자호출");
 }
 
 public Animal(String msg) {
  System.out.print(msg+":");
 }
 
 
 public void sound() {
  System.out.print("울음소리 : ");
 }
}
class Dog extends Animal {
 public Dog() {
  super("하하하"); 
  System.out.print("Dog 생성자호출");
 }
 
 @Override
 public void sound() {
  super.sound();
  System.out.print("멍멍");
 }
}

public class DogTest {
 public static void main(String[] args) {
  Dog animal1 = new Dog();
  animal1.sound();
  
 }
}


//하하하:Dog 생성자호출울음소리 : 멍멍

