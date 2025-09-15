import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        // Objeto para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Variáveis para armazenar os números
        double numero1, numero2;
        int operacao;

        // Solicita os números ao usuário
        System.out.println("--- Calculadora Básica ---");
        System.out.print("Digite o primeiro número: ");
        numero1 = scanner.nextDouble();

        System.out.print("Digite o segundo número: ");
        numero2 = scanner.nextDouble();

        // Apresenta o menu de operações
        System.out.println("\nEscolha a operação:");
        System.out.println("1. Soma");
        System.out.println("2. Subtração");
        System.out.println("3. Multiplicação");
        System.out.println("4. Divisão");
        System.out.print("Digite o número da operação: ");
        operacao = scanner.nextInt();

        // Variável para armazenar o resultado
        double resultado;

        // Estrutura de decisão para realizar a operação
        switch (operacao) {
            case 1:
                resultado = numero1 + numero2;
                System.out.println("Resultado da soma: " + resultado);
                break;
            case 2:
                resultado = numero1 - numero2;
                System.out.println("Resultado da subtração: " + resultado);
                break;
            case 3:
                resultado = numero1 * numero2;
                System.out.println("Resultado da multiplicação: " + resultado);
                break;
            case 4:
                // Lógica para evitar divisão por zero
                if (numero2 != 0) {
                    resultado = numero1 / numero2;
                    System.out.println("Resultado da divisão: " + resultado);
                } else {
                    System.out.println("Erro: Divisão por zero não é permitida.");
                }
                break;
            default:
                System.out.println("Opção de operação inválida.");
        }

        // Fecha o scanner para evitar vazamento de recursos
        scanner.close();
    }
}
