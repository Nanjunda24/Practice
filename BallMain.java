package home_practice_object;

public class BallMain {
	
	public static void main(String[] args) {
		
		//Accessing 
		
		Ball b=new Ball("Nanjunda K M", 21,12345);
		
		
      	b.display();
		
		System.out.println("**********************************");
		
		System.out.println(b.name);
		
		Ball b2=new Ball("CHaran H G" ,22,2345612);
		
		System.out.println("**************************************");
		
		b2.display();
	}

}
