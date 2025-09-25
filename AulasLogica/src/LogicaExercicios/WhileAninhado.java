package LogicaExercicios;

public class WhileAninhado {

    //exercicio 8

    public static void main(String[] args) {
        int i = 1;
        while (i <=3) {
            int j = 1;
            while (j <= 3) {
                System.out.println(i * j + " ");
                j++;
            }
            System.out.println();
            i++;
        }
    }

}
