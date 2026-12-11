
public class p1 {

    String name;
    int rollNo;
    int age;

    void displayDetails() {
        System.out.println("Student name: " + name);
        System.out.println("Student roll no: " + rollNo);
        System.out.println("Student age: " + age);
    }

    public static void main(String[] args) {

        p1 s1 = new p1();

        s1.name = "Shankar";
        s1.rollNo = 101;
        s1.age = 21;

        s1.displayDetails();
    }
}
