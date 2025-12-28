import java.util.Scanner;

public class UserMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of users: ");
        int size = Integer.parseInt(sc.nextLine());
        User[] arr = new User[size];

        String name, address, mobileNo;

        for (int i = 0; i < size; i++) {
            System.out.println("Name");
            name = sc.nextLine();

            System.out.println("Address");
            address = sc.nextLine();

            System.out.println("Mobile No");
            mobileNo = sc.nextLine();

            arr[i] = new User(name, address, mobileNo);
        }

        System.out.println("\n--- User Details ---");
        for (User u : arr) {
            u.display();
            System.out.println();
        }

        sc.close();
    }
}
