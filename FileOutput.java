import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.PrintWriter;

public class FileOutput {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("input.txt", false);
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter pw = new PrintWriter(bw);

            pw.println("Welcome to java programming!");
            pw.println("Writing to File");
            pw.println("II CSE A - File Writer");

            pw.close(); 
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
