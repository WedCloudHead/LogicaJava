package academy.devdojo.estruturascondicionais;

/* Dado um determinado numero inteiro imprima se ele é impar ou par
Resto da divisao por 2 se for par sempre vai ser 0
senao vai ser impar
( + - / * % )
*/
public class ImparOuPar {
    public static void main(String[] args) {
        int numero = 32;
        if ((numero % 2) == 0) {
            System.out.println("Esse numero é par: " + (numero % 2));
        } else {
            if ((numero % 2 != 0)) {
                System.out.println("Esse numero é impar: " + (numero % 2));

            }

        }
    }
}
