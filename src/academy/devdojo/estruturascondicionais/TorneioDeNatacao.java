package academy.devdojo.estruturascondicionais;

/* Eu como usuario gostaria de ter o nome e a idade de participante de um torneio de natação e que o sistema
imprimisse da segunte forma.
menor que 10 anos: <nome> participara da categoria Infantil
entre 11 e 15 anos: <nome>  participara da categoria Juvenil
entre 16 e 19 anos: <nome>  participara da categoria Pré-adulto
acima de 20 anos: <nome>  participara da categoria Adulto
COMPLEMENTO
processo de desenvolvimento de software metodologias ageis SCRUM
*/
public class TorneioDeNatacao {
    public static void main(String[] args) {
        String nome = "Jorge";
        int idade = 23;
        if (idade < 11) {
            System.out.println(nome + " participara da categoria infantil");
        } else if (idade >= 11 && idade <= 15) {
            System.out.println(nome + " participara da categoria juvenil");
        } else if (idade >= 16 && idade <= 19) {
            System.out.println(nome + " participara da categoria pre-adulto");
        } else {
            System.out.println(nome + " participara da categoria adulto");
        }
    }
}
