public class MainClass {
    public static void main(String[] args) {
        StudentClass s1 = new StudentClass(1, "Barath", "SECE");
        StudentClass s2 = new StudentClass(2, "Anand", "SECE");
        s1.display();
        s2.display();
    }
}

class StudentClass {
    Integer id;
    String name;
    String collegeName;

    public StudentClass() {
    }

    public StudentClass(Integer id, String name, String collegeName) {
        this.id = id;
        this.name = name;
        this.collegeName = collegeName;
    }

    public void display() {
        System.out.println("Student Details");
        System.out.println("Id " + this.id);
        System.out.println("Name " + this.name);
        System.out.println("College Name " + this.collegeName);
    }
}
