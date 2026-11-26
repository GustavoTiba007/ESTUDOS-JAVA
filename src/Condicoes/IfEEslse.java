package Condicoes;

public class IfEEslse {
    static void main() {
        String ninja = "Naruto";
        int idade = 40;
        short nmrDeMissoes = 51;
        boolean podeSeTornarHokage = true;
        String rank;

        if (idade >= 5 && idade < 15 && nmrDeMissoes >= 5 && nmrDeMissoes <= 19 && podeSeTornarHokage == false) {
            System.out.println("O " + ninja + " não está preparado para ser HOKAGE, e o rank dele é " + (rank = "CHUNIN"));
        } else if (idade >= 15 && idade <= 25 && nmrDeMissoes <= 20 && podeSeTornarHokage == false) {
            System.out.println("O " + ninja + " não está preparado pra se tornar HOKAGE, e o rank dele é " + (rank = "JONIN"));
        } else if (idade >= 26 && idade <= 35 && nmrDeMissoes <= 50 && podeSeTornarHokage == false) {
            System.out.println("O " + ninja + " não está preparado pra se tornar HOKAGE, e o rank dele é " + (rank = "ANBU"));
        } else if (idade >= 36 && idade <= 50 && nmrDeMissoes >= 51 && podeSeTornarHokage == true) {
            System.out.println("O " + ninja + " não está preparado pra se tornar HOKAGE, e o rank dele é " + (rank = "KAGE"));
        } else {
            System.out.println("Você ainda é muito betinha");
        }
    }
}

