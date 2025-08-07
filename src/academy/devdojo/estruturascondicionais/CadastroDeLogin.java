package academy.devdojo.estruturascondicionais;

import java.util.Scanner;

/* Eu, como administrador do sistema, gostaria de permitir que os proprios usuarios cadastrassem
onome de usuario (login) no sistema para agilizar o processo de migraçao do sistema antigo para novo.

usuario nao pode deixar o login vazio "", ou criar um usuario com login "admin" ou "administrador".
se o valor entrado for valido, o sistema devera exibir uma mensagem "<nome do usuario> cadastrado com sucesso"
senao o sistema devera mostrar o erro "Usuario invalido"
*/
public class CadastroDeLogin {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite seu nome de usuário:");
        String nome = input.next();
        if (nome.equalsIgnoreCase("admin") || nome.equals("") || nome.equalsIgnoreCase("administrador")) {
            System.out.println("Nome inválido");
        } else {
            System.out.println("Nome de usuário válido");

        }
    }
}