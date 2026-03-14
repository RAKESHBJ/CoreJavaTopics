package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/*
 * BufferedReader - BufferedReader is faster than FileReader because it reads data in chunks.
 */

public class BufferedReader1 {

	 public static void main(String[] args) {

	        try {
	            FileReader fr = new FileReader("sample.txt");
	            BufferedReader br = new BufferedReader(fr);

	            String line;

	            while ((line = br.readLine()) != null) {
	                System.out.println(line);
	            }

	            br.close();
	            fr.close();
	        }
	        catch (IOException e) {
	            System.out.println("Error reading file.");
	        }
	    }
}
