package Constructor;

/* CopyConstructor - Java does not provide a built-in copy constructor like C++, but we can create one.
 */

public class CopyConstructor {

	    int id;
	    String name;

	    // Parameterized Constructor
	    CopyConstructor(int i, String n) {
	        id = i;
	        name = n;
	    }

	    // Copy Constructor
	    CopyConstructor(CopyConstructor obj) {
	        id = obj.id;
	        name = obj.name;
	    }

	    void display() {
	        System.out.println("ID: " + id);
	        System.out.println("Name: " + name);
	    }

	    public static void main(String[] args) {

	        CopyConstructor obj1 =
	                new CopyConstructor(102, "Anita");

	        CopyConstructor obj2 =
	                new CopyConstructor(obj1);

	        obj1.display();
	        obj2.display();
	    }
	}