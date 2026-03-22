package home_practice_object;

public class NestedIf {
	
	public static void main(String[] args) {
		
	
	
	//nested if 
	
	String admin="Nanjunda";
	String password="Nanjunda@2004";
	
	if(admin=="Nanjunda") {
		
		if(password=="Nanjunda@2004") {
			System.out.println("Password is correct !!");
			System.out.println("Login Successfull!!!");
		}
		else {
			System.out.println("incorrect password!!!");
		}
	}
		
	else {
		System.out.println("Admin incorect!!");
	}
	}
	
	

}
