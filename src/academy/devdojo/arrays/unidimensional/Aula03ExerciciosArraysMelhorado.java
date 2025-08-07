package academy.devdojo.arrays.unidimensional;

import java.util.Scanner;

public class Aula03ExerciciosArraysMelhorado {
    public static void main(String[] args) {
        int[] array1 = new int[3];
        int[] array2 = new int[3];
        int[] array3 = new int[3];
        Scanner scanner = new Scanner(System.in);
        String resultadoMultiplicadoArrays = "";
        for (int i = 0; i < array1.length; i++) {
            System.out.println("Vetor 1, posiçao " + i + ": ");
            array1[i] = scanner.nextInt();
            System.out.println("Vetor 2, posiçao " + i + ": ");
            array2[i] = scanner.nextInt();
            array3[i] = array1[i] * array2[i];
            resultadoMultiplicadoArrays = resultadoMultiplicadoArrays + array3[i] + " ";
        }
        System.out.print("A multiolicaçoes dos vetores é: "+ resultadoMultiplicadoArrays);
    }
}
