package HashSet;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	public static void main(String[] args) {
	   HashSet hash = new HashSet<>();
	   hash.add("Neeraj");
	   hash.add(100);
	   hash.add("New delhi");
	   hash.add(123);
	   hash.add("India");
	   System.out.println(hash);
	   hash.remove(100);
	   System.out.println(hash);
	   System.out.println("is contain Neeraj:"+hash.contains("Neeraj"));
	   
	     Iterator i = hash. iterator();
	     while(i.hasNext()) {
	    	 System.out.println(i.next());
	    	 
	     }
	   
           hash.clear();
           System.out.println("hash is" + hash);
	}

}
