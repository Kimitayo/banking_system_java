package principal;

import java.util.ArrayList;
import java.util.Scanner;
import modelo.Conta;
import modelo.ContaCorrente;
import modelo.ContaPoupanca;
import interfaces.ITributavel;

public class Main {

    // uma array pra listar as contas
    static ArrayList<Conta> listaDeContas = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = 0;

        while (opcao != 7) {
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar o teclado buffer

            switch (opcao) {
                case 1:
                    criarConta();
                    break;
                case 2:
                    realizarDeposito();
                    break;
                case 3:
                    realizarSaque();
                    break;
                case 4:
                    realizarTransferencia();
                    break;
                case 5:
                    listarContas();
                    break;
                case 6:
                    calcularTributos();
                    break;
                case 7:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        }

        scanner.close();
    }

    // MENU

    public static void exibirMenu() {
        System.out.println("\n========================================");
        System.out.println("        BANCO BRASILEIRO - MENU");
        System.out.println("========================================");
        System.out.println("1. Criar Conta");
        System.out.println("2. Realizar Depósito");
        System.out.println("3. Realizar Saque");
        System.out.println("4. Realizar Transferência");
        System.out.println("5. Listar Contas");
        System.out.println("6. Calcular Total de Tributos");
        System.out.println("7. Sair");
        System.out.println("========================================");
        System.out.print("Escolha uma opção: ");
    }

    // OPCAO 1

    public static void criarConta() {
        System.out.print("Digite o nome do cliente: ");
        String nome = scanner.nextLine();

        System.out.println("Escolha o tipo de conta:");
        System.out.println("1 - Conta Corrente");
        System.out.println("2 - Conta Poupança");
        System.out.print("Opção: ");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        if (tipo == 1) {
            ContaCorrente cc = new ContaCorrente(nome);
            listaDeContas.add(cc);
            System.out.println("Conta Corrente criada com sucesso! Número: " + cc.getNumero());
        } else if (tipo == 2) {
            ContaPoupanca cp = new ContaPoupanca(nome);
            listaDeContas.add(cp);
            System.out.println("Conta Poupança criada com sucesso! Número: " + cp.getNumero());
        } else {
            System.out.println("Tipo inválido!");
        }
    }

    // OPCAO 2

    public static void realizarDeposito() {
        System.out.print("Digite o número da conta: ");
        int numero = scanner.nextInt();

        Conta conta = buscarConta(numero);

        if (conta != null) {
            System.out.print("Digite o valor do depósito: ");
            double valor = scanner.nextDouble();
            conta.depositar(valor);
        } else {
            System.out.println("Conta não encontrada!");
        }
    }

    // OPCAO 3

    public static void realizarSaque() {
        System.out.print("Digite o número da conta: ");
        int numero = scanner.nextInt();

        Conta conta = buscarConta(numero);

        if (conta != null) {
            System.out.print("Digite o valor do saque: ");
            double valor = scanner.nextDouble();

            if (conta.sacar(valor)) {
                System.out.println("Saque realizado com sucesso!");
            }
        } else {
            System.out.println("Conta não encontrada!");
        }
    }

    // TRANSFERENCIA

    public static void realizarTransferencia() {
        System.out.print("Digite o número da conta de origem: ");
        int numeroOrigem = scanner.nextInt();

        System.out.print("Digite o número da conta de destino: ");
        int numeroDestino = scanner.nextInt();

        Conta origem = buscarConta(numeroOrigem);
        Conta destino = buscarConta(numeroDestino);

        if (origem != null && destino != null) {
            System.out.print("Digite o valor da transferência: ");
            double valor = scanner.nextDouble();

            if (origem.transferir(valor, destino)) {
                System.out.println("Transferência realizada com sucesso!");
            }
        } else {
            System.out.println("Conta de origem ou destino não encontrada!");
        }
    }

    // OPCAO LISTAR CONTAS

    public static void listarContas() {
        if (listaDeContas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada!");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("         LISTA DE CONTAS");
        System.out.println("========================================");

        for (Conta conta : listaDeContas) {
            String tipo = "";
            if (conta instanceof ContaCorrente) {
                tipo = "Conta Corrente";
            } else if (conta instanceof ContaPoupanca) {
                tipo = "Conta Poupança";
            }
            System.out.println(conta + " | Tipo: " + tipo);
        }

        System.out.println("========================================");
    }

    // OPCAO 6

    public static void calcularTributos() {
        double totalTributos = 0.0;

        for (Conta conta : listaDeContas) {
            if (conta instanceof ITributavel) {
                ITributavel contaTributavel = (ITributavel) conta;
                totalTributos += contaTributavel.calcularTributos();
            }
        }

        System.out.println("\n========================================");
        System.out.println("Total de tributos a recolher: R$ " + totalTributos);
        System.out.println("========================================");
    }

    // Pra auxiliar

    public static Conta buscarConta(int numero) {
        for (Conta conta : listaDeContas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        return null;
    }
}