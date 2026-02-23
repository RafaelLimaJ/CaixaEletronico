import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) {
        int saldo = 10000;
        Scanner scanner = new Scanner(System.in);
        while(true) {
            System.out.println("\n--- Caixa Eletrônico ---");
            System.out.println("Saldo: " + saldo);
            System.out.println("1 - Depositar \n2 - Sacar \n3 - Sair");

            int UserChoice = scanner.nextInt();

            if (UserChoice == 1) {
                saldo = Deposito(saldo);
            }
            else if(UserChoice == 2) {
                saldo = Saque(saldo);
            }
            else {
                break;
            }
        }
        System.out.println("Sistema encerrado.");
    }

    public static int Saque(int saldo) {
        System.out.println("Digite quanto deseja sacar: ");
        Scanner sc = new Scanner(System.in);
        int ValorSacado = sc.nextInt();

        if (ValorSacado > saldo) {
            System.out.println("Erro: Saldo Insuficiente!");
        } else {
            saldo = saldo - ValorSacado;
            System.out.println("Saque de " + ValorSacado + " realizado.");
        }
        return saldo;
    }

    public static int Deposito(int saldo) {
        System.out.println("Digite quanto deseja depositar: ");
        Scanner sc = new Scanner(System.in);
        int ValorDepositado = sc.nextInt();

        saldo = saldo + ValorDepositado;

        System.out.println("Depósito de " + ValorDepositado + " realizado.");
        return saldo;
    }
}