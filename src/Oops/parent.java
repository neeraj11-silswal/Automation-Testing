package Oops;

public class parent {

	public void property()
	{
		System.out.println("Gold|Silver|land");
	}
	
	public void marry()
	{
		System.out.println("sara");
	}
	
	class A extends parent 
	{
		public void marry()
		{
			System.out.println("saumya");
		}
		
	}

	public static void main(String[] args)
	{
		 parent p1 = new parent ();
		 p1.property();
         p1.marry();   
         
	}
}


