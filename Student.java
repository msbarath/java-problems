public class Student {
    private int id;
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return "Student[id: " + id + ", name: " + name + "]";
    }


    public static void main(String[] args) {
        Student s = new Student();
        s.setId(300);
        s.setName("Barath");
        System.out.println(s);
    }
}
