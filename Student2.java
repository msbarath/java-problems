public class Student2 {
    private Integer id;
    private String name;
    private String collegeName;

    public Student2() {
    }

    public Student2(Integer id, String name, String collegeName) {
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

    public String toString() {
        return "Student2[id: " + id + ", name: " + name + ", college: " + collegeName + "]";
    }
}
