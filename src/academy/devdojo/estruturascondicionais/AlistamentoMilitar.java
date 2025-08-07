package academy.devdojo.estruturascondicionais;

import java.util.Scanner;

/* Processo de cadastramento militar:
sexo, sendo valido apenas M e F e idade.
se o sexo for M e a idade for maior ou igual a 18 o sistema deve imprimir, alistamento obrigatorio.
se o sexo for M e a idade for menor que 18, sistema deve imprimir, alistamento não permitido.
se o sexo for F e a idade for maior ou igual a 18 o sistema deve perguntar se a pessoa quer se alistar.
se o sexo for F e a idade for menor que 18, sistema deve imprimir, alistamento não permitido.
*/
public class AlistamentoMilitar {
    public static void main(String[] args) {
        Scanner milico = new Scanner(System.in);
        System.out.println("Qual seu sexo?");
        String sexo = milico.next();
        if (sexo.equalsIgnoreCase("feminino ") || sexo.equalsIgnoreCase("masculino")) ;
        System.out.println("Qual sua idade?");
        int idade = milico.nextInt();
        if (idade < 18) {
            System.out.println("Alistamento não permitido");
        } else if (idade >= 18 && sexo.equalsIgnoreCase("masculino")) {
            System.out.println("Alistamento obrigatorio");
        } else if (idade >= 18 && sexo.equalsIgnoreCase("feminino")) {
            System.out.println("Você deseja se alistar?");
            sexo = milico.next();
            if (sexo.equalsIgnoreCase("sim")) {
                System.out.println("Alistamento concluido, seja bem vinda");
            } else if
            (sexo.equalsIgnoreCase("não")) {
                System.out.println("Obrigado");


            }
        }
    }
}
/* A forms como professor fez:
        public class Alistamento  Militar {
            public static void main(String[] args) {
                char sexo = 'F';
                int idade = 18;
                if ((sexo == 'M' || sexo == 'F') && idade < 18) {
                    System.out.println("Alistamento não permitido");
                } else if (sexo == 'M' && idade >= 18) {
                    System.out.println("Alistamento obrigatorio");
                } else if (sexo == 'F' && idade >= 18) {
                    System.out.println("Você deseja se alistar?");
                }
            }
        }
         */