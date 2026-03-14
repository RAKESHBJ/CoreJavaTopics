package ExceptionHandling;

import java.io.*;

public class Exception5 {

	//Using throws Keyword - Used to declare exception in method signature.

	static void checkFile() throws IOException {
        FileReader file = new FileReader("test.txt");
    }

    public static void main(String[] args) {
        try {
            checkFile();
        } 
        catch (IOException e) {
            System.out.println("File not found!");
        }
    }
}
    
