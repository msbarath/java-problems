import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class CharIO {
    public static void main(String[] args) throws IOException {
        char a, b;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter first character (a): ");
        a = br.readLine().charAt(0);

        System.out.print("Enter second character (b): ");
        b = br.readLine().charAt(0);

        System.out.println("You entered:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
