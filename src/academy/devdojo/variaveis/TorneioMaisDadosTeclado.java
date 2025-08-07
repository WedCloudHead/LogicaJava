package academy.devdojo.variaveis;

import java.util.Scanner;

public class TorneioMaisDadosTeclado {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite seu nome:");
        String nome = teclado.next();
        System.out.println("O nome digitado foi: " + nome);
        System.out.println("Digite sua idade:");
        int idade = teclado.nextInt();
        System.out.println("A idade digitada foi: " + idade);
        if (idade < 11) {
            System.out.println(nome + " participara da categoria infantil");
        } else if (idade >= 11 && idade <= 15) {
            System.out.println(nome + " participara da categoria juvenil");
        } else if (idade >= 16 && idade <= 19) {
            System.out.println(nome + " participara da categoria pre-adulto");
        } else {
            System.out.println(nome + " participara da categoria adulto");
        }
    }
}

