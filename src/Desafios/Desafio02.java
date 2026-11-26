package Desafios;

import java.util.Scanner;

public class Desafio02 {
    static void main() {

        Scanner sc = new Scanner(System.in);
        int NUMERO_MAX = 3;
        String[] ninjas = new String[NUMERO_MAX];

        int menu = 0;
        int ninjasCadastrados = 0;
        System.out.println();

        while (menu != 3){

            System.out.println("===== Menu Ninja =====");
            System.out.println("1. Cadastrar Ninja");
            System.out.println("2. Listar Ninjas");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");
            menu = sc.nextInt();
            sc.nextLine();

            switch (menu){
                case 1:
                    if (ninjasCadastrados < NUMERO_MAX) {
                        System.out.print("Escreva o nome do ninja: ");
                        String nomeNinja = sc.nextLine();
                        ninjas[ninjasCadastrados] = nomeNinja;
                        ninjasCadastrados++;
                        System.out.println("Ninja cadastrado com SUCESSO!!");
                    } else {
                        System.out.println("A lista de ninjas está cheia");
                    }
                    break;
                case 2:
                    if (ninjasCadastrados == 0) {
                        System.out.println("Nenhum ninja foi enocntrado.");
                    } else {
                        System.out.println("========= Lista de ninjas =======");
                        for (int i = 0; i < ninjas.length; i++) {
                            System.out.println(ninjas[i]);
                        }
                        }
                    break;
                case 3:
                    System.out.println("Programa finalizado com sucesso");
                    break;

                default:
                    System.out.println("Opção inválida, escolha entre de 1 a 3");
                    break;
            }
        }
    }

    }


