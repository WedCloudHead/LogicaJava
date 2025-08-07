package academy.devdojo.estruturascondicionais;

/* 1) Dado um determinado salario se o salario for maior que 4500 imprima 30% do valor
senao imprima 15% do valor
2) Utilize apenas uma variavel para guardar o resultado e imprimir no final
3) Diga na impressao se é 30% ou 15%
 */
public class CalculadoraImpComCondicional {
    public static void main(String[] args) {
        float salario = 4700.50F;
        if (salario > 4500) {
            float trintaPorCento = salario * 0.3F;
            System.out.println("30% = " + trintaPorCento);
        } else {
            if (salario < 4500) {
                float quinzePorCento = salario * 0.15F;
                System.out.println("15% = " + quinzePorCento);
            }
        }
    }
}

    /* 2) assim fica a expressao caso eu queira saber o valor final:
    public static void main( String[] args) {
        float salario = 4700.50F;
        float resultado = 0F;
        if (salario > 4500) {
            resultado = salario * 0.3F;
        } else {
        resultado = salario * 0.15F;
        }
        System.out.println("valor final eh: " + resultado);
        }
        }
      3) resolvendo desafio 3
      public static void main(String[] args) {
            float salario = 4700.50F;
            float resultado = 0F;
            String porcentagem = "";
            if (salario > 4500) {
            resultado = salario * 0.3F;
            porcentagem = "30%";
            } else {
                resultado = salario * 0.15F;
                porcentagem = "15%";
           }
           System.out.println("O valor final em porcentagem de "porcentagem+" é de "+resultado);
       }
     }
    */