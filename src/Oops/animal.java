package Oops;

interface animal {
	
	void sound();
	void sleep();
	void angry();

}
class Dog2 implements      animal{
	
	public void sound()
	{
		System.out.println("My dog is barking");
	  }

	public void sleep() {
		System.out.println("My Dog is sleeping now");
	}
		public void angry() {
			System.out.println("My Dog is angry");
		}
	}


 class  puppy{
    
    public static void main(String[] args) {
        
        // Creating object using interface reference
        Dog2 myDog = new Dog2();
        
        // Calling methods
        myDog.sound();
        myDog.sleep();
        myDog.angry();
    }
}