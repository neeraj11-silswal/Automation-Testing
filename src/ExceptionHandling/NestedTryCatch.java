package ExceptionHandling;

public class NestedTryCatch {

	public static void main(String[] args) {
		try {
			System.out.println("First  Try Block");
			int a = 100;
			int b = 100/0;
		try {
			System.out.println("Second  Try Block");
			String text = null;
			System.out.println(text.length());
			
			try {
				int [] a1=new int  [3];
				a1 [5]= 100;
			}catch (Exception e) {
				System.out.println("First Catch  Block");
				e.printStackTrace();
		
			}
	    
		}catch (Exception e) {
			System.out.println("Second catch Block");
			e.printStackTrace();
		}

	}catch (Exception e) {
		System.out.println("Third catch Block");
		e.printStackTrace();
		
	}finally {
		System.out.println("This is finally block it will  execute alwayes");
	}
      
	}
}
