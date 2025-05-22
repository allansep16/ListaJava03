package lista03;

import java.util.Scanner;

public class PercentualVotos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o número total de eleitores: ");
        int totalEleitores = sc.nextInt();

        System.out.println("Digite o número de votos válidos: ");
        int votosValidos = sc.nextInt();

        System.out.println("Digite o número de votos nulos: ");
        int votosNulos = sc.nextInt();

        System.out.println("Digite o número de votos brancos: ");
        int votosBrancos = sc.nextInt();

        double percentualValidos = (votosValidos / (double) totalEleitores) * 100;
        double percentualNulos = (votosNulos / (double) totalEleitores) * 100;
        double percentualBrancos = (votosBrancos / (double) totalEleitores) * 100;

        System.out.println("Percentual de votos válidos: " + percentualValidos + "%");
        System.out.println("Percentual de votos nulos: " + percentualNulos + "%");
        System.out.println("Percentual de votos brancos: " + percentualBrancos + "%");

        sc.close();
    }
}