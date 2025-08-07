package academy.devdojo.arrays.unidimensional;

public class Aula01IntroducaoArrays {
    public static void main(String[] args) {
        double nota1 = 7.5;
        double nota2 = 4.4;
        double nota3 = 5;
        double nota4 = 6.9;
        double media = (nota1 + nota2 + nota3 + nota4) / 4;
        System.out.println(media);
        System.out.println("-----------------------");
        double[] notas  = new double[4];
        notas[0] = 7.5;
        notas[1] = 4.4;
        notas[2] = 5;
        notas[3] = 6.9;
        System.out.println(notas[0]);
        System.out.println(notas[1]);
        System.out.println(notas[2]);
        System.out.println(notas[3]);
    }
}

/* tudo que esta acima da divisoria "-------" é so pra demontrar a diferença
entre escrever manualmente e oq esta abaixo é a forma automatizada de escrever
a mesma coisa usando arrays.
*/