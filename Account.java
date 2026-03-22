package home_practice_object;

public class Account {
	
	String name="Nanjunda K M";            //static variable declared when want to share common thing or message to each obect 
	                                        //you will use static variable.
	long account_No=73090100045714L;
	long phone_No=80888913797L;
	
	String address="Nagamangala,Mandya,Karnataka";
	int pin_code=571432;
	double account_balance=100.0;
	static String bank_name ="Bank of Baroda";
	String email="nanjundakm753@gmail.com";
	
	static void account_name() {                         //static variable must be  static method()
		                                                //when you want use static variable  in method ,that must be also  static method
		System.out.println("Bank name :" +bank_name);
		
	}
	
	void display() {
		System.out.println("Name: " +name);
		System.out.println("Account No: "+account_No);
		System.out.println("phone No: " +phone_No);
		System.out.println("address: " +address);
		System.out.println("Pin code: " +pin_code);
		System.out.println("Account balannce: "+account_balance);
		System.out.println("Gmail :" +email);
		System.out.println();
	}
	
	//updating category 
	
	void balance(double new_amount) {
		account_balance= account_balance+new_amount;
		System.out.println("After deposition of amount " +new_amount+ "Rupees: "  +account_balance);
	}
	
	void update_phone_no(long new_phone) {
		
		phone_No=new_phone;
		
		System.out.println("The updated phone no: "+phone_No);
		
	}
	
	void update_mail(String new_mail) {
		
		email=new_mail;
		System.out.println("Updated G-mail: "+email);
		
	}

}
