import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];

        // Receber as 8 notas do aluno
        System.out.println("Digite as 8 notas anuais do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.printf("Nota %d: ", i + 1);
            notas[i] = scanner.nextDouble();
        }

        // Calcular médias bimestrais
        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[2 * i] + notas[2 * i + 1]) / 2;
        }

        // Calcular médias semestrais
        double[] mediasSemestrais = new double[2];
        for (int i = 0; i < 2; i++) {
            mediasSemestrais[i] = (mediasBimestrais[2 * i] + mediasBimestrais[2 * i + 1]) / 2;
        }

        // Calcular média final
        double mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Exibir resultados
        System.out.println("\nMédias Bimestrais:");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Bimestre %d: %.2f%n", i + 1, mediasBimestrais[i]);
        }

        System.out.println("\nMédias Semestrais:");
        for (int i = 0; i < 2; i++) {
            System.out.printf("Semestre %d: %.2f%n", i + 1, mediasSemestrais[i]);
        }

        System.out.printf("\nMédia Final: %.2f%n", mediaFinal);

        scanner.close();
    }
}