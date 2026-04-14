package ExceptionHandling;

public class TryCatch {

	public static void main(String[] args) {
	try {
	 int a = 100;
	 int b = 100/0;
}catch(Exception e) {
	System.out.println("Wrong logic implemented");
    e.printStackTrace();
}
	}
}
