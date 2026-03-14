package FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {

	public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("sample.txt");
            writer.write("Hello, this is Java File Handling!");
            writer.close();

            System.out.println("Successfully written to file.");
        } 
        catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }
}
