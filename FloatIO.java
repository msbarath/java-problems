import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class FloatIO {
    public static void main(String args[]) throws IOException {
        int a;
        float b;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter an int value (a): ");
        a = Integer.parseInt(br.readLine());

        System.out.print("Enter a float value (b): ");
        b = Float.parseFloat(br.readLine());

        System.out.printf("a: %d, b: %.2f\n", a, b);
    }
}
