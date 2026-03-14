package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileReadWrite1 {

	public static void main(String[] args) {

        try {
            // Writing to file
            FileWriter fw = new FileWriter("demo.txt");
            fw.write("Java File Handling Example\n");
            fw.write("Reading and Writing file.");
            fw.close();

            // Reading from file
            FileReader fr = new FileReader("demo.txt");
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
            fr.close();
        }
        catch (IOException e) {
            System.out.println("Error occurred.");
        }
    }
}
