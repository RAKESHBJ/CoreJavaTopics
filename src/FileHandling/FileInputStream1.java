package FileHandling;

import java.io.FileInputStream;
import java.io.IOException;

/* FileOutputStream is used to write byte data to a file.
 */

public class FileInputStream1 {

	 public static void main(String[] args) {

	        try {
	            FileInputStream fis = new FileInputStream("output.txt");

	            int i;
	            while ((i = fis.read()) != -1) {
	                System.out.print((char) i);
	            }

	            fis.close();
	        }
	        catch (IOException e) {
	            System.out.println("Error reading file.");
	        }
	    }
}
