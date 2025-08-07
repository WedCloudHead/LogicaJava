package academy.devdojo.estruturascondicionais.switchcase;

/* ...os usuarios possam digitar o tipo da conta e o sistema imprima qual a porcentagem de
juros que aquela conta irá oferecer. Com o intuito de agilizar o acesso as informaçoes
os tipos de contas sao:
conta poupança 0.05%
conta corrente 0.02%
conta investimento 0.01%
caso a conta nao exista imprima conta inexistente.
*/
public class Aula02TipoDeConta {
    public static void main(String[] args) {
        String conta = "CONTA POUPANÇA";
        switch (conta) {
            case "CONTA POUPANÇA":
                System.out.println("0.05%");
                break;
            case "CONTA CORRENTE":
                System.out.println("0.02%");
                break;
            case "CONTA INVESTIMENTO":
                System.out.println("0.1%");
                break;
            default:
                System.out.println("CONTA INEXISTENTE");
                break;

        }
    }
}
