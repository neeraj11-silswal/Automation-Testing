package ExceptionHandling;

public class MultiTryCatch {

	public static void main(String[] args) {
		try {
			int a = 10;
		int  result = a/0;
		try {
			String  text = null;
			int length = text.length();
		}catch(ArithmeticException e) {
			System.out.println("First Catch ");
			e.printStackTrace();
		}
		}catch(Exception e) {
			System.out.println("Second Catch");
			e.printStackTrace();
		}

	}

}
