package Oops;

public class superConst {
                 superConst(){
                	 System.out.println("hii");
                 }
}

 class sub extends superConst {
	 sub(){
		 super(); // now if we remove this constructor will run automatically.
	 System.out.println("hellow");
 }
 
 
  public static void main(String[] args) {
	sub obj = new sub();

}
 }