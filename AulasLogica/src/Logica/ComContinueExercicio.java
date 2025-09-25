package Logica;

public class ComContinueExercicio {
    public static void main(String[] args) {
        int numero = 1;
        while (numero <= 10) {
            if (numero == 3) { numero++;
            }
            int m = 1;
            while (m <= 10) {
                System.out.println(numero * m + " ");
                m++;
            }
            System.out.println();
            numero++;
        }
    }

}
