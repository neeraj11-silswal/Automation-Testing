package string;

public class Stringinfo {

	public static void main(String[] args) {
		String name= "Neeraj";
		String name2= "neeraj";
		String name3= "Neeraj";
		System.out.println(name);
		System.out.println(name2);
		
		System.out.println(name.equals(name2));
		System.out.println(name2.equals(name3));
		System.out.println(name.equals(name3));
		System.out.println(name2.equalsIgnoreCase(name3));
		System.out.println(name.equalsIgnoreCase(name2));
		
	    String finalstring = name+name2+name3;
	      System.out.println(finalstring);//
	    
	    String secstring = name.concat(name).concat(name2);
	    System.out.println(secstring);
		
	    String naam = new String("Vivek");
	    String naam2 = new String("raj");
	    
	    System.out.println(naam=naam2);
	    System.out.println(naam==naam2);
		
		
		

	}

}
