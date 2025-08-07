package academy.devdojo.laçosderepetiçao.whiles;

import java.util.Scanner;

/*o usuario gostaria de ter um menu visivel que seja navegavel atraves de numeroos
o menu deve ser exibido da seguinte forma:
1. Calcular imposto
2. Depositar salario
3. Sair
*/
public class Aula03Menu {
    public static void main(String[] args) {
        int escolha = 0;
        Scanner teclado = new Scanner(System.in);
        while (escolha != 3) {
            System.out.println("1. Calcular imposto:");
            System.out.println("2. Depositar salario:");
            System.out.println("3. Sair:");
            System.out.println("Escolha uma opção:");
            escolha = teclado.nextInt();
            if (escolha == 3) {
                System.out.println("Obrigado, volte sempre.");
            }
        }
    }
}
