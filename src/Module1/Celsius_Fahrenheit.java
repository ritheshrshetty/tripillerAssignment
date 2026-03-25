package Module1;

import java.util.Scanner;

public class Celsius_Fahrenheit {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter temperature in Celsius: ");
            double celsius = sc.nextDouble();
            double fahrenheit = (celsius * 1.8) + 32;
            System.out.println(celsius + "°C is equal to " + fahrenheit + "°F");
        }
    }

