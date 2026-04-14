package Oops;

public class Method {
	  void show() {
		System.out.println("parent method");
	}
}
class method2 extends Method{
	 void show() {
		 System.out.println("child  method");
	 }
	
      void display() {
    	  super.show();
      }

	public static void main(String[] args) {
          method2 obj = new method2();
         obj.display();

	}

}

