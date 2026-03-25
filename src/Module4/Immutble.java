package Module4;


public class Immutble {
    public static void main(String[] args) {
        String s1="rithesh";
        s1.concat("setty");

        System.out.println(s1);

        String s2 =s1.concat(" shetty");
        System.out.println(s2);
    }
}