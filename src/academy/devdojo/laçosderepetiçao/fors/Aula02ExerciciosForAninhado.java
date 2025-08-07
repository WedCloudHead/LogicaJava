package academy.devdojo.laçosderepetiçao.fors;

public class Aula02ExerciciosForAninhado {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Tabuada de multiplicação do: "+ i);
            for (int j = 1; j <=10; j++) {
                System.out.println(i + "x" + j + " = "+(i * j));
            }
        }
    }
}
/* lembrando que o for executa em camada no loop e a cada vez que a camada
for executada ele volta executando so que somando + 1 a o valor que vc pedir
isso tudo dentro das condiçoes estipuladas por vc.
*/
