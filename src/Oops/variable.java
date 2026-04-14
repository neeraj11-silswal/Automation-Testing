package Oops;

 class variable{
     int a = 10;
}

 class child extends variable{
	 int a = 20;
	 
	 void show() {
		 System.out.println("parent  variable:" +super. a);
		 System.out.println("child   variable:" + a);
	 }

	public static void main(String[] args) {
	
           child obj = new child();
           obj.show();
	}

}
