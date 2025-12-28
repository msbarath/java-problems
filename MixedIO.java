import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MixedIO {
    public static void main(String[] args) throws IOException {
        int a;
        char b;
        float c;
        char d;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter an integer (a): ");
        a = Integer.parseInt(br.readLine());

        System.out.print("Enter a character (b): ");
        b = br.readLine().charAt(0);

        System.out.print("Enter a float value (c): ");
        c = Float.parseFloat(br.readLine());

        System.out.print("Enter another character (d): ");
        d = br.readLine().charAt(0);

        System.out.println("\nYou entered:");
        System.out.println("int a = " + a);
        System.out.println("char b = " + b);
        System.out.println("float c = " + c);
        System.out.println("char d = " + d);
    }
}
