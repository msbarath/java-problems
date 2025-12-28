import java.util.Scanner;

public class StudentMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int size = sc.nextInt();
        sc.nextLine();

        Student2[] arr = new Student2[size];

        for (int i = 0; i < size; i++) {
            System.out.println("\nEnter the " + (i + 1) + " Student Data:");

            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("College: ");
            String college = sc.nextLine();

            Student2 s = new Student2(id, name, college);
            arr[i] = s;
        }

        System.out.println("\n--- Student List ---");
        for (Student2 s1 : arr) {
            System.out.println(s1);
        }

        sc.close();
    }
}
