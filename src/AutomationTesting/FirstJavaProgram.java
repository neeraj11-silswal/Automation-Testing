package AutomationTesting;

public class FirstJavaProgram {
	
	static int varSec = 98789;//static variable
    public  static void firstMethod() {//local variable start
	int num = 12345;
     String city = "newyork";
     System .out.println(num);
     System .out.println(city);
     System .out.println(varSec);
     
}//local variable finish
    public static void main(String[] args) {
    	FirstJavaProgram.firstMethod();//call local variable
    	 System .out.println(varSec);//call static variable
    }
	
}

