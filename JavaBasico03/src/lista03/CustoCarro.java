package lista03;

import java.util.Scanner;

public class CustoCarro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o custo de fábrica do carro: ");
        double custoFabrica = sc.nextDouble();

        double percentualDistribuidor = 0.28;
        double percentualImpostos = 0.45;

        double custoDistribuidor = custoFabrica * percentualDistribuidor;
        double custoImpostos = custoFabrica * percentualImpostos;

        double custoFinal = custoFabrica + custoDistribuidor + custoImpostos;
        System.out.println("O custo final do carro ao consumidor é: " + custoFinal);

        sc.close();
    }
}