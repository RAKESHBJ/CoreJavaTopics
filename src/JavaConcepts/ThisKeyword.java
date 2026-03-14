package JavaConcepts;

/* This refers to the current object of the class.
 * ✔ this.id = id differentiates instance variable and local variable.
 */

public class ThisKeyword {

		int id;
	    String name;

	    ThisKeyword(int id, String name) {
	        this.id = id;       // Refers to current object variable
	        this.name = name;
	    }

	    void display() {
	        System.out.println(id + " " + name);
	    }

	    public static void main(String[] args) {
	    	ThisKeyword s1 = new ThisKeyword(101, "Rahul");
	        s1.display();
	    }
}
