package Condicoes;

import java.util.Scanner;

public class Ternarios {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número de missões: ");
        short numeroDeMissoes =  sc.nextShort();
        String nivelDoNinja = (numeroDeMissoes >= 10) ? "Esse ninja pode passar para o nível CHUNIN" : "Esse ninja completou o número mínimo de missões";
        System.out.println("------------------------------");
        System.out.println(nivelDoNinja);

        sc.close();
    }
}
