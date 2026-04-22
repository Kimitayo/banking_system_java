package modelo;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(String cliente) {
        super(cliente);
    }

    @Override
    public boolean sacar(double valor) {
        if (getSaldo() >= valor) {
            setSaldo(getSaldo() - valor);
            return true;
        } else {
            System.out.println("Saldo insuficiente");
            return false;
        }
    }

    @Override
    public boolean transferir(double valor, Conta destino) {
        if (sacar(valor)) {
            destino.depositar(valor);
            return true;
        } else {
            return false;
        }
    }
}