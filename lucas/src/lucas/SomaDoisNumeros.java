package lucas;
import java.util.Scanner;

public class SomaDoisNumeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita o primeiro número
        System.out.print("Digite o primeiro número inteiro: ");
        int numero1 = scanner.nextInt();

        // Solicita o segundo número
        System.out.print("Digite o segundo número inteiro: ");
        int numero2 = scanner.nextInt();

        // Calcula a soma
        int soma = numero1 + numero2;

        // Exibe o resultado
        System.out.println("A soma dos dois números é: " + soma);

        scanner.close();
    }
}