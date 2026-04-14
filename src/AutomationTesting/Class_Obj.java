package AutomationTesting;

public class Class_Obj {
      String name = "Tommy";
      String breed = "Bull Dog";
      int Height = 5;
      
      public void barking() {
    	 System.out.println(name + " is Barking");
      }
      
      
      public void Eating() {
    	 System.out.println(name + " is Eating");
      }
      
      
      public void brave() {
    	 System.out.println( name+ " is brave");
      }
	
	public static void main(String[] args) {
		Class_Obj ClassObj = new Class_Obj();
		System.out.println(ClassObj.name);
		System.out.println(ClassObj.breed);
		System.out.println(ClassObj.Height);
		
		
ClassObj.barking();
ClassObj.Eating();
ClassObj.brave();

	}

}
