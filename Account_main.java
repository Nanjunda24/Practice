package home_practice_object;

public class Account_main {
	
	public static void main(String[] args) {
		
		//accessing data 
		
		//static variables and statc methods are called  with the CalssName.methodName() 0r ClassName.VariableName
		
		Account.account_name();
		
		//non static methods or variables are called with the help of object
		
		Account a=new Account();
		
		a.display();
		a.balance(240.567);
		a.update_phone_no(9886360968L);
		a.update_mail("Nanjundakm2004@gamil.com");
		
		
		
	}

}
