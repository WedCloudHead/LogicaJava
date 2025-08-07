package academy.devdojo.laçosderepetiçao.whiles;

import java.util.Scanner;

public class Aula05DoWhile {
    public static void main(String[] args) {
        int desejaContinuar = 1;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("PLAYER 1: Digite um numero de 1 a 10");
            int num1 = scanner.nextInt();
            System.out.println("PLAYER 2: Digite um numero de 1 a 10");
            int num2 = scanner.nextInt();
            System.out.println("sua resposta está:" + (num1 == num2));
            System.out.println("-----------------------------------------");
            System.out.println("Deseja continuar?");
            System.out.println("1.sim");
            System.out.println("2.não");
            desejaContinuar = scanner.nextInt();
        } while (desejaContinuar == 1);

    }
}
/* esse novo metodo do no while vai melhor explicado no maratona java
porem basicamente ele serve para que no while o do seja executado pelo
menos uma vez, diferente do break que so para ou pula a linha.
nesse caso ele deixou o while no final com a descriçao (desejaContinuar == 1);
porque ta classicificado como while e while so executa se for true, no caso
ali se a resposta for 1 que no caso é true o while é executado e o compilador
volta a ler o do e assim retorna um "loop" so que teoricamente so quando
while é true. se o while recebe 2 que no caso é false o compilador
simplismente encerra o programa.
 */