package home_practice_object;

public class Methods {
	
	//there two types in method 1] static method
//	                            2] non-static method
	
	
	//static method   :is used to share common message or note for all object . 
//	ex:college name is same for all student but   students are different object ex:nanjunda,kiran,charan ....like that
//student are different but college name is same for every one
	
	//static methopd
	
//	syntax : access specifier(optional)  static return type MethodName (formal arguments) 
	
//	formal arguments means defined in method definition.
	
	
	public static void collegeName() {                     //void method only ysed for printing .modify or update, exprssion; ,
		System.out.println("Rajarajeswari college of Engineering");
	}
	
	public static int age() {
		int age=21;//when we use return type other than void return statement is mandatory.
		return age ;
	}
	
	//non-static method :here there is no static keyword. method declare without static keyword is called non-static method.
	
//	syntax : access specifier(optinal) return type MethodName (formal arguments)
	
	public void college_name() {
		System.out.println("BGS INDP PU COLLEGE NAGAMANGALA");
	}
	
	public int person_age() {    //return statement is mandatory for other than void return type.
		int age=23;
		return age;
		
	}
	
	//formal arguments : or parameters
	
	public static  String name( String name) {        //formal argumets passing in method 
		return name;
	}
	
	
	
	public static void  person_name(String person_name) {    //void method doesn't return any value;
		
		System.out.println("The name is : " +person_name);
	}
	
	
	//non static 
	
	public   String $name( String name) {        //formal argumets passing in method 
		return name;
	}
	
	
	
	public  void  $person_name(String person_name) {    //void method doesn't return any value;
		
		System.out.println("The name is : " +person_name);
	}
	
	
	
	
	
}
