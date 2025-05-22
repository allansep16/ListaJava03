package lista03;

import java.util.Scanner;

public class Antecessor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int numero = sc.nextInt();

        int antecessor = numero - 1;
        System.out.println("O antecessor do número é: " + antecessor);

        sc.close();
    }
}
