package TypeCasting;

/* Downcasting (Manual)
 */

public class Downcasting {

	public static void main(String[] args) {

        Animal obj = new Dog();  // Upcasting
        Dog d = (Dog) obj;       // Downcasting
        d.bark();
    }
}
