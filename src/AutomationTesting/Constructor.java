package AutomationTesting;

public class Constructor {

	  String name ;//instance variable 
	  int Rollno;//instance variable
	  
	 Constructor (  String name , int Rollno)
	  {
		  this.name = name;
		  this.Rollno= Rollno;
	  }//local variable
	 public static void main(String[] args)
	 {
		   Constructor c1 = new Constructor("Neeraj", 112);//object creation
		   Constructor c2 = new Constructor("subhash", 182);  //object creation 
		   System.out.println(c1.name +".."+c1.Rollno);
		   System.out.println(c2.name +".."+c2.Rollno);
	 }
}