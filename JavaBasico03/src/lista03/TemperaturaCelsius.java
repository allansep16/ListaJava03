package lista03;

 import java.util.Scanner;

public class TemperaturaCelsius {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a temperatura em Fahrenheit: ");
 double fahrenheit = sc.nextDouble();

        double celsius = (fahrenheit - 32) * 5 / 9;
        System.out.println("A temperatura em Celsius é: " + celsius);

        sc.close();
    }
}
