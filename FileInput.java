import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileInput {
    public static void main(String[] args) {
        File file = new File("sample.txt"); 
        try {
            Scanner sc = new Scanner(file); 
            while (sc.hasNextLine()) {
                String str = sc.nextLine(); 
                System.out.println(str);    
            }
            sc.close(); 
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
