package academy.devdojo.laçosderepetiçao.whiles;

import java.util.Scanner;

public class Aula04ExercicioLogin {
    public static void main(String[] args) {
        final String login = "Kratos";
        final String passoword = "God";
        boolean exibirTelaLogin = true;
        Scanner scanner = new Scanner(System.in);
        while (exibirTelaLogin) {
            System.out.println("Digite seu login:");
            String loginDigitado = scanner.nextLine();
            System.out.println("Digite sua senha:");
            String senhaDigitado = scanner.nextLine();
            if (login.equals(loginDigitado) && passoword.equals(senhaDigitado)) {
                System.out.println("Acesso concedido");
                exibirTelaLogin = false;
                break;
            }
            System.out.println("Acesso negado");

        }
        System.out.println("Fim do programa");
    }
}


 