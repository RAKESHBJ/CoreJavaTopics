package FileHandling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class TryWithResources1 {

	public static void main(String[] args) {

        try (FileWriter fw = new FileWriter("example.txt");
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write("This is try-with-resources example.");
            System.out.println("Data written successfully.");
        }
        catch (IOException e) {
            System.out.println("Error occurred.");
        }
    }
}
