package academy.devdojo.estruturascondicionais;/*
Receba uma idade como entrada
Se a idade for maior que 18 imprima "adulto"
senão imprima "não é adulto"
*/

public class VerificaIdade {
    public static void main(String[] args) {
        int idade = 18;
        // --, !=, >=, >, <=, <
        if (idade > 17) {
            System.out.println("Não é adulto");
        } else {
            System.out.println("È adulto");
        }
    }
}
