package lista03;

import java.util.Scanner;

public class SalarioVendedor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o número de carros vendidos: ");
        int carrosVendidos = sc.nextInt();

        System.out.println("Digite o valor total das vendas: ");
        double totalVendas = sc.nextDouble();

        System.out.println("Digite o salário fixo do vendedor: ");
        double salarioFixo = sc.nextDouble();

        System.out.println("Digite o valor da comissão por carro vendido: ");
        double comissaoPorCarro = sc.nextDouble();

        double comissaoTotal = carrosVendidos * comissaoPorCarro;
        double comissaoBonus = totalVendas * 0.05;

        double salarioFinal = salarioFixo + comissaoTotal + comissaoBonus;
        System.out.println("O salário final do vendedor é: " + salarioFinal);

        sc.close();
    }
}