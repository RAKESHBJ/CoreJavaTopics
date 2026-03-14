package JavaConcepts;

/* The finalize() method is called by Garbage Collector before destroying an object.
 */

public class Finalize {

		    protected void finalize() {
		        System.out.println("Finalize method called");
		    }

		    public static void main(String[] args) {

		    	Finalize obj1 = new Finalize();
		    	Finalize obj2 = new Finalize();

		        obj1 = null;
		        obj2 = null;

		        System.gc();   // Requesting Garbage Collector
		    }
		}
