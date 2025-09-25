package LogicaExercicios;

public class IfElseIf {

    //exercicio 4

    public class Classificacao {
        public static void main(String[] args) {
            int idade = 15;
            if (idade < 12) {
                System.out.println("criança");
            } else if (idade < 18) {
                System.out.println("Adolecente");
            } else if (idade < 60) {
                System.out.println("Adulto");
            } else {
                System.out.println("Idoso");
            }
        }
    }

}
