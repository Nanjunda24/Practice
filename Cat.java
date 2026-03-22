package home_practice_object;

public class Cat {
	    static int count = 0;

	    // Static method
	    static void showCount() {
	        System.out.println("Total students: " + count);
	    }

	    // Non-static method
	    void enroll() {
	        count++;
	        System.out.println("Student enrolled.");
	    }
	

	public class Main {
	    public static void main(String[] args) {
	        Cat s1 = new Cat();
	        s1.enroll();

	        Cat s2 = new Cat();
	        s2.enroll();

	        // Call static method using class name
	        Cat.showCount();
	    }
	

	}
}
