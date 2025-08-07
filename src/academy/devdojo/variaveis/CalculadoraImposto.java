package academy.devdojo.variaveis;/*criar uma classe
aceitar um valor de entrada de salario
definir o valor da porcentagem
calcular a porcentagem
*/

public class CalculadoraImposto {
    public static void main(String[] args) {
        float salario = 2500.00F;
        float porcentagem = 30;
        float porcentagemDoSalario = salario * (porcentagem / 100);
        System.out.println(porcentagemDoSalario);

    }
}