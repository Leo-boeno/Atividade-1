import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe o número da conta: ");
        int numero = sc.nextInt();
        sc.nextLine();

        System.out.print("Informe o nome do titular: ");
        String titular = sc.nextLine();

        System.out.print("Deseja informar um depósito inicial (s/n)? ");
        char opcao = sc.next().charAt(0);

        Conta conta;
        if (opcao == 's' || opcao == 'S') {
            System.out.print("Informe o valor do depósito inicial: ");
            double depositoInicial = sc.nextDouble();
            conta = new Conta(numero, titular, depositoInicial);
        } else {
            conta = new Conta(numero, titular);
        }

        System.out.println("\nDados da conta:");
        System.out.println(conta);

        System.out.print("\nInforme um valor para depósito: ");
        double valorDeposito = sc.nextDouble();
        conta.deposito(valorDeposito);
        System.out.println("Dados atualizados:");
        System.out.println(conta);

        System.out.print("\nInforme um valor para saque: ");
        double valorSaque = sc.nextDouble();
        conta.saque(valorSaque);
        System.out.println("Dados atualizados:");
        System.out.println(conta);

        sc.close();
    }
}
