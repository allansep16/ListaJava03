package lista03;

import java.util.Scanner;

public class IdadeEmDias {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite sua idade em anos: ");
        int anos = sc.nextInt();

        System.out.println("Digite os meses adicionais: ");
        int meses = sc.nextInt();

        System.out.println("Digite os dias adicionais: ");
        int dias = sc.nextInt();

        int idadeEmDias = (anos * 365) + (meses * 30) + dias;
        System.out.println("Sua idade em dias é: " + idadeEmDias);

        sc.close();
    }
}