package Oops;

/* Class - A class is a blueprint for creating objects.
 */

public class Class {

	    int id;
	    String name;

	    void display() {
	        System.out.println("ID: " + id);
	        System.out.println("Name: " + name);
	    }

	    public static void main(String[] args) {
	    	Class s1 = new Class();
	        s1.id = 101;
	        s1.name = "Rahul";
	        s1.display();
	    }
}
