package Logica;

public class WhileAninhadoExercicio {
    public static void main(String[] args) {
        int numero = 1;
        while (numero <= 10) {
            int m = 10;
            while (m <= 10) {
                System.out.println(numero * m + " ");
                m++;
            }
            System.out.println();
            numero++;
        }
    }
}
