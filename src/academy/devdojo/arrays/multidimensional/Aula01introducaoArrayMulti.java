package academy.devdojo.arrays.multidimensional;

public class Aula01introducaoArrayMulti {
    public static void main(String[] args) {
        int[][] arrayMulti1 = new int[2][3];
        arrayMulti1[0][0] = 22;
        arrayMulti1[0][1] = 11;
        arrayMulti1[0][2] = 32;
        arrayMulti1[1][0] = 44;
        arrayMulti1[1][1] = 66;
        arrayMulti1[1][2] = 55;
        System.out.println("Array 0-0= "+ arrayMulti1[0][0]);
        System.out.println("Array 0-1= "+ arrayMulti1[0][1]);
        System.out.println("Array 0-2= "+ arrayMulti1[0][2]);
        System.out.println("Array 1-0= "+ arrayMulti1[1][0]);
        System.out.println("Array 1-1= "+ arrayMulti1[1][1]);
        System.out.println("Array 1-2= "+ arrayMulti1[1][2]);
    }
}

/* arrays multidimensionais sao tambem chamados de matrizes, quando tem 2
dimensoes ele tera por exemplo a sintaxe "int[][]" (sendo int para inteiros).
de 3 dimensoes "int[][][]", de 4 dimensoes "int[][][][]" e etc...
cada dimensao tera posiçoes de quantas dimensoes voce quiser, como por exemplo
de 2 dimensoes "int[][] *nome qualquer* = new int [2][2]" sendo o primeiro 2
a representaçao do primeiro int: "int[][]" e o segundo 2 a representaçao de
quantas posiçoes essas duas primeiras dimensoes tera.
por exemplo, se eu quiser um array multi de 3 dimensoes com 2 posiçoes
sera representado assim: "int[][][] *nome qualquer* = new int[3][2]".
se fosse um array de 2 dimensoes com 3 posiçoes seria assim:
"int[][] *nome qualquer* = new int[2][3]".
lembrando que cada posiçao e cada dimensao recebe contagem de divisoes
 começando sempre do zero, como por emxemplo:
 "int[]=0 []=1 *nome qualquer* = new int[2]=[]0+[]1
[3]=[]0+1+2 []0+1+2 []0+1+2". (teste)
 */