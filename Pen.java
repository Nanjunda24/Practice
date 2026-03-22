package home_practice_object;

public class Pen {
	
	String name;
	int age ;
	
	Pen(){
		this("Nanjunda", 21);
		
		System.out.println("Default constructor calling ......");
		
	}
	
	Pen(String name,int age){
		this.name=name;
		this.age=age;
		System.out.println("Parameterized constructor calling.......");
	}
}
