public class User {
    String name;
    String address;
    String mobileNo;

    public User(String name, String address, String mobileNo) {
        this.name = name;
        this.address = address;
        this.mobileNo = mobileNo;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Mobile No: " + mobileNo);
    }
}
