package Logica;

public class SwitchAninhadoExercicio {
    public static void main(String[] args) {
        int categoria = 1;
        int opcao = 3;

        switch (categoria) {
            case 1 -> {
                System.out.println("Categoria esportes");
                switch (opcao) {
                    case 1 -> System.out.println("volei");
                    case 2 -> System.out.println("basquete");
                    case 3 -> System.out.println("futebol");
                }
            }
        }
    }

}
