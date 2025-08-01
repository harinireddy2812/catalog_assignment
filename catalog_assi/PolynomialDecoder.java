import java.io.*;
import org.json.simple.*;
import org.json.simple.parser.*;

public class PolynomialDecoder {
    public static void main(String[] args) {
        // Your decoding logic here...
        
        int C = 3;  // Replace this with your actual computed value

        // Writing to output.txt
        try {
            PrintWriter writer = new PrintWriter("output.txt");
            writer.println("Decoded Constant (C): " + C);
            writer.close();
            System.out.println("Result written to output.txt");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to file.");
            e.printStackTrace();
        }
    }
}
