package Condicoes;

public class LacosDeRepeticao {
    static void main(String[] args) {

        int idade = 0;
        int idadeNecessaria = 18;

        //ESTRUTURA COM WHILE

        while (idade < idadeNecessaria) {
            idade++;
            if (idade <= 17) {
                System.out.println("Proibido dirigir! Você ainda tem: " + idade);
            } else {
                System.out.println("Parabéns! Você já pode dirigir, sua idade é: " + idade);
            }

            //ESTRUTURA COM FOR

            for (int i = 0; i <= idadeNecessaria; i++) {
                if (i <= 17) {
                    System.out.println("Proibido dirigir! Você ainda tem: " + i);
                } else {
                    System.out.println("Parabéns! Você já pode dirigir, sua idade é: " + i);
                }

            }
        }
    }
}





