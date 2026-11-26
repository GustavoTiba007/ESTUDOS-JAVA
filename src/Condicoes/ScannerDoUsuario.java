package Condicoes;

import java.util.Scanner;

public class ScannerDoUsuario {
    static void main() {

        //VARIÁVEIS E SCANNER
        Scanner sc = new Scanner(System.in);
        String nome ;
        int idade;
        double salario;

        //INPUT
        System.out.println("----------------------------------------------");
        System.out.println("Digite seu nome: ");
        nome = sc.nextLine();
        System.out.println("Digite sua idade: ");
        idade = sc.nextInt();
        System.out.println("Digite seu salario: (SOMENTE NÚMERO)");
        salario = sc.nextDouble();

        //OUTPUT
        System.out.println("----------------------------------------------");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Salario: R$" + salario);
        System.out.println("----------------------------------------------");

        sc.close();


    }
}
