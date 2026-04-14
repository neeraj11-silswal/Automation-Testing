package Oops;

//Abstract class
abstract class Animal {

// Abstract method (no body)
abstract void sound();

// Concrete method
void sleep() {
   System.out.println("Animal is sleeping...");
}
}
//Subclass
class Dog extends Animal {

// Implementing abstract method
void sound() {
   System.out.println("Dog barks");
}
}
public class Bill {
public static void main(String[] args) {
   
   // Animal a = new Animal(); ❌ Not allowed (cannot instantiate abstract class)

   Animal myDog = new Dog();  // Polymorphism
   myDog.sound();             // Calls Dog's implementation
   myDog.sleep();             // Calls concrete method from Animal
}
}
