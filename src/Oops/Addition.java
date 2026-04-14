package Oops;

public class Addition {

	public void add(int a,int b) {
		int C = a+b;
		System.out.println("Addition" + C);
	}
	
	public void add(int a,int b,int c) {
		int D = a+b+c;
		System.out.println("Addition"  + D);
	}
	
	public void add(double a,double b) {
		double C = a+b;
		System.out.println("Addition" + C);
	}
	public static void main(String[] args) {
	Addition add = new Addition();
	add.add(12,123 );
	add.add(110,120, 220);
	add.add(12.7, 123.60);

	}

}
