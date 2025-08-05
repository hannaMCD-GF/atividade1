import java.util.Scanner;

public class ConversaoTemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar ao usuário que digite a temperatura em Celsius
        System.out.print("Digite a temperatura em graus Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // Calcular a temperatura em Fahrenheit
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        // Calcular a temperatura em Kelvin
        double kelvin = celsius + 273.15;

        // Exibir os resultados de forma clara
        System.out.println("\nTemperatura original: " + celsius + " °C");
        System.out.println("Convertendo para Fahrenheit: " + fahrenheit + " °F");
        System.out.println("Convertendo para Kelvin: " + kelvin + " K");

        scanner.close();
    }
}