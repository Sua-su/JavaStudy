package test;

class Animal {
 public Animal() {
  System.out.print("11");
 }

 public void sound() {
  System.out.println("4");
 }
}

class Dog extends Animal {
 public Dog() {
  System.out.print("21");
 }

 public void sound() {
  System.out.println("3");
 }
}

public class DogTest {
 public static void main(String[] args) {
  Animal d = new Animal();
  d.sound();
 }
}

//114