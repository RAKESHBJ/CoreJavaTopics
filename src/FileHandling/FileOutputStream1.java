package FileHandling;

import java.io.FileOutputStream;
import java.io.IOException;

/* FileOutputStream is used to write byte data to a file.
 */

public class FileOutputStream1 {

	public static void main(String[] args) {

        try {
            FileOutputStream fos = new FileOutputStream("output.txt");

            String data = "Hello Java FileOutputStream";
            fos.write(data.getBytes());  // convert string to bytes

            fos.close();
            System.out.println("Data written successfully.");
        }
        catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }	
}
