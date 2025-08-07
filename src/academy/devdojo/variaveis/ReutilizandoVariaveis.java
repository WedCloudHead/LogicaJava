package academy.devdojo.variaveis;

/*crie uma variável que irá guardar o valor de um salário
calcule a porcentagem desse salario, sendo os valores da porcentagem
30%
15%
5%
a cada vez que você calcular guarde o resultado em uma variavel
imprima o resultado e reutulize a variavel que guarda o resultado para o novo
calculo

*/
public class ReutilizandoVariaveis {
    public static void main(String[] args) {
        double salario = 3000;
        double resultado = salario * 0.3;
        System.out.println("30% eh: " + resultado);
        resultado = salario * 0.15;
        System.out.println("15% eh: " + resultado);
        resultado = salario * 0.05;
        System.out.println("5% eh " + resultado);


    }
}