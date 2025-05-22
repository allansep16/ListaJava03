package lista03;

 import java.util.Scanner;

public class ReajusteSalario {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o salário atual do funcionário: ");
        double salario = sc.nextDouble();

        System.out.println("Digite o percentual de reajuste: ");
        double percentual = sc.nextDouble();

        double novoSalario = salario + (salario * percentual / 100);
        System.out.println("O novo salário do funcionário é: " + novoSalario);

        sc.close();
    }
}