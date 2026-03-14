package FileHandling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/* BufferedWriter is used to write character data efficiently.
 */

public class BufferedWriter1 {

	public static void main(String[] args) {

        try {
            FileWriter fw = new FileWriter("buffered.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("BufferedWriter example in Java");
            bw.newLine();
            bw.write("Writing data efficiently.");

            bw.close();
            fw.close();

            System.out.println("Data written using BufferedWriter.");
        }
        catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }
}
