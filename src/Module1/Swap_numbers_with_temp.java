package Module1;

import java.util.Scanner;

public class Swap_numbers_with_temp {
    public static void main(String[] args) {
        int a, b, temp;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number (a): ");
        a = sc.nextInt();
        System.out.println("Enter the second number (b): ");
        b = sc.nextInt();
        System.out.println("Before swapping: a = " + a + ", b = " + b);
        temp = a;
        a = b;
        b = temp;
        System.out.println("After swapping: a = " + a + ", b = " + b);
    }
}

