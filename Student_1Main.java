package home_practice_object;

public class Student_1Main {
	public static void main(String[] args) {
		
		//object create
		
		Student_1 s1=new Student_1("Nanjunda K M" ,21);
		
		System.out.println("Name :" +s1.name);
		System.out.println("Age : "+s1.age);
		s1.display();
	}

}
