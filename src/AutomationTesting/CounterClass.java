package AutomationTesting;

public class CounterClass {

	  int i = 0;
	  static int  j = 0;
	
	  public CounterClass() {
		  i++;
		  j++;
		  System.out.println("value of i:"+i);
		  System.out.println("value of j:"+j);
	  }
	  
	public static void main(String[] args) {
		CounterClass counter = new CounterClass();
		CounterClass counter2 = new CounterClass();
		CounterClass counter3 = new CounterClass();

	}

}
