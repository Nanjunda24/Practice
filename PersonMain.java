package home_practice_object;

public class PersonMain {
	
	public static void main(String[] args) {
		
		//accessed via object
		
		Person p=new Person();
		
		p.name="Nanjunda";
		p.USN="1RR22IS028";
		p.age=21;
		p.phone_No=8088913797L;
		p.address="Bangalore";
		
		
		System.out.println("Name: " +p.name);
		System.out.println("USN : "+p.USN);
		System.out.println("Age: "+p.age);
		System.out.println("Phone Number: "+p.phone_No);
		System.out.println("Address: "+p.address);
		
		System.out.println();
		
		System.out.println("**********Another Object with Dieffrent Peson datails with the same constructor*******");
		System.out.println();
		
		Person s=new Person();
		
		s.name="Charan";
		s.USN="1RR22CS033";
		s.age=21;
		s.phone_No=90909090L;
		s.address="Nagarbavi";
		
		System.out.println("Name: " +s.name);
		System.out.println("USN : " +s.USN);
		System.out.println("Age : " +s.age);
		System.out.println("Phon_Number : "+s.phone_No);
		System.out.println("Address: "+s.address);
		
	}

}
