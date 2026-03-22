package home_practice_object;

public class Ball {
	
	String name;
	int age;
	int roll;
	
	//cinstructor oveloading
	
	Ball(){
		
	}
	
	Ball(String name){
		this.name = name;
		
	}
	Ball(String name, int age){
		this.name=name;
		this.age=age;
	}
	Ball(String name, int age , int roll){
		this.name=name;
		this.age=age;
		this.roll=roll;
	}
	
	void display() {
		System.out.println(name+"------"+age +"---"+roll);
	}
	

}
