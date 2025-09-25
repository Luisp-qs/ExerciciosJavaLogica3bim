package LogicaExercicios;

public class SwitchSimples {

    //exercicio 5

    public static void main(String[] angs) {
        int dia = 3;
        switch (dia) {
            case 1 -> System.out.println("Domingo");
            case 2 -> System.out.println("Segunda");
            case 3 -> System.out.println("Terça");
            case 4 -> System.out.println("Quarta");
            case 5 -> System.out.println("Dia Inválido");
        }
    }
}
