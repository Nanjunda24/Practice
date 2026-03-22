package home_practice_object;

public class MethodsMain {
	
	public static void main(String[] args) {
		
//		accessing    Static with the help of ClassNamedata
		
		Methods.collegeName();
		
		Methods.age();         //this method is execute not print the data so we need to print the method to display the data in console.
		
		System.out.println(Methods.age());   //data will display in the console.
		
//		accessing non-statoic data with the help of object
		
		new Methods().college_name();
		
//		or another way 
		
		Methods m=new Methods();   //better way
		
		m.college_name();
		
		
		m.person_age(); //this method is execute not print the data so we need to print the method to display the data in console.
		
		System.out.println(m.person_age());  //data will display in the console.
		
		System.out.println();
		
		System.out.println("Formal arguments");
		
		System.out.println();
		
		//formal  arguments or parameters 
		
		Methods.name("Nanjunda");  //actual arguments.  need to print
		System.out.println(Methods.name("Nanjunda"));
		
		Methods.person_name("Charan");
		System.out.println();
		
		//non-static 
		
		m.$name("Likhi");
		System.out.println(m.$name("Likhi"));
		
		
		m.$person_name("Karthik");
		
		
		
		
		
		
		
		
		
	}

}
