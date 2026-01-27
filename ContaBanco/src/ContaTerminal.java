import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o número da Conta:");
        int numeroConta = sc.nextInt();
        sc.nextLine(); // limpa o buffer

        System.out.println("Digite o número da Agência:");
        String agencia = sc.nextLine();

        System.out.println("Digite o nome do Cliente:");
        String nomeCliente = sc.nextLine();

        System.out.println("Digite o saldo da Conta:");
        double saldoBancario = sc.nextDouble();

        

        System.out.println();
        System.out.println(
            "Olá " + nomeCliente +
            ", obrigado por criar uma conta em nosso banco. " +
            "Sua agência é " + agencia +
            ", conta " + numeroConta +
            " e seu saldo R$  %.2f%n " + saldoBancario +
            " já está disponível para saque."
        );

        sc.close();
    }
}