import java.util.Scanner;

public class SIOExample {
    public static void main(String[] args) {
        int a;
        char b;
        float c;
        char d;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer (a): ");
        a = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter a character (b): ");
        b = sc.nextLine().charAt(0);

        System.out.print("Enter a float value (c): ");
        c = Float.parseFloat(sc.nextLine());

        System.out.print("Enter another character (d): ");
        d = sc.nextLine().charAt(0);

        System.out.println("You entered:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("d = " + d);

        sc.close();
    }
}
