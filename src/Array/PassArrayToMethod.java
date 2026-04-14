package Array;

public class PassArrayToMethod {

	public static void findMin(int arrayOne[]) {
		int min = arrayOne[0];
		for(int i=1; i< arrayOne.length;i++) {
			if(min>arrayOne[i])
			min = arrayOne[i];
		}
	
	   System.out.println("minimum element is:" +min);
	}
	public static void main(String[] args) {

		PassArrayToMethod pass = new PassArrayToMethod ();
	    int arrayTest[] = {12,55,79,96,34};
	    pass.findMin(arrayTest);
	}

}
