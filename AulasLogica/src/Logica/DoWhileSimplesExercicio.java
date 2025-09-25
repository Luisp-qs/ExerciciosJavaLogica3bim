package Logica;

import java.util.Scanner;

public class DoWhileSimplesExercicio {
    public static void main(String[] args) {
        int numero = 1;
        while (numero <= 100 ) {
            System.out.println(numero);
            numero++;
        }
        Scanner sc = new Scanner(System.in);
        int num;
        do {
            System.out.println("Digite um numero(-1 para sair): ");
            num = sc.nextInt();
        } while (num != -1);
        sc.close();
    }
}
