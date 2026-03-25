package Module3;

public class Constructor {
    String name;
    int marks;

    Constructor(String n, int m) {
        name = n;
        marks = m;
    }

    void details() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}
class display {
    public static void main(String[] args) {

        Constructor s1 = new Constructor("rithesh", 90);

        s1.details();
    }

}
