package Condicoes;

import java.util.Scanner;

public class SwitchCase {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("ESCOLHA SEU ANIME PREFERIDO");
        System.out.println("-------------------------------");
        System.out.println("1 - AOT");
        System.out.println("2 - OP");
        System.out.println("3 - HxH");
        System.out.println("4 - DGB");
        System.out.println("-------------------------------");
        System.out.print("DIGITE AQUI: ");

        int escolhaDeAnime =  sc.nextInt();
        System.out.println();

        switch (escolhaDeAnime) {
            case 1:
                System.out.println("PARABÉNS!! Você tem bom gosto.");
                System.out.println("Sua escolha foi: " + escolhaDeAnime);
                System.out.println("Receba agora sua frase de efeito: ");
                System.out.println();
                System.out.println("AOT - “A liberdade tem um preço que nem todos estão dispostos a pagar.”");
                break;
            case 2:
                System.out.println("PARABÉNS!! Você tem bom gosto.");
                System.out.println("Sua escolha foi: " + escolhaDeAnime);
                System.out.println("Receba agora sua frase de efeito: ");
                System.out.println();
                System.out.println("OP - “Os sonhos são infinitos para quem tem coragem de persegui-los.”");
                break;
            case 3:
                System.out.println("PARABÉNS!! Você tem bom gosto.");
                System.out.println("Sua escolha foi: " + escolhaDeAnime);
                System.out.println("Receba agora sua frase de efeito: ");
                System.out.println();
                System.out.println("HxH - “A verdadeira força nasce da determinação de nunca desistir.”");
                break;
            case 4:
                System.out.println("PARABÉNS!! Você tem bom gosto.");
                System.out.println("Sua escolha foi: " + escolhaDeAnime);
                System.out.println("Receba agora sua frase de efeito: ");
                System.out.println();
                System.out.println("DGB - “Sempre existe um novo nível a alcançar e um limite a superar.”");
            default:
                System.out.println("NÚMERO INVÁLIDO. Escolha entre 1 e 4");
        }

        sc.close();
    }
}
