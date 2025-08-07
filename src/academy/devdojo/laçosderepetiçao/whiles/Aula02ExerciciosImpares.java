package academy.devdojo.laçosderepetiçao.whiles;

import java.util.Scanner;

/* o usuario gostaria de imprimir todos os numeros impares de 0 ate o valor escolhido
pelo usuario
*/
public class Aula02ExerciciosImpares {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite o valor desejado:");
        int valorFinal = teclado.nextInt();
        int i = 0;
        while (i <= valorFinal) {
            if (i % 2 != 0) ;
            System.out.println("O valor impar digitado foi:" + i);
        }
        i = i + 1;
    }
}