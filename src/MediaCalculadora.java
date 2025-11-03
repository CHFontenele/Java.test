import java.util.Scanner;

public class MediaCalculadora {

	public static void main(String[] args) {

		// Declaração de variáveis
		final int TOTAL_NUMEROS = 4;
		double[] numeros = new double[TOTAL_NUMEROS];
		double soma = 0.0;
		double media;

		// Criação do Scanner para leitura de dados
		Scanner scanner = new Scanner(System.in);

		// Processamento de dados
		for (int i = 0; i < TOTAL_NUMEROS; i++) {
			// Mensagem ao usuário
			System.out.print("Digite um número: ");

			// Entrada de dados
			numeros[i] = scanner.nextDouble();

			// Soma dos números
			soma += numeros[i];
		}

		// Processamento de dados
		media = soma / TOTAL_NUMEROS;

		// Saída de resultados
		System.out.println("A média das 4 notas digitadas é: " + media);

		// Fechar o scanner
		scanner.close();
	}

}
