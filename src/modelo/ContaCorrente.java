package modelo;

import interfaces.ITributavel;

public class ContaCorrente extends Conta implements ITributavel {
    public ContaCorrente(String cliente) {
        super(cliente);
    }

    // metodos
    @Override
    public boolean sacar(double valor) {
        double valorTotal = valor + (valor*0.05);

        if (getSaldo() >= valorTotal) {
            setSaldo(getSaldo() - valorTotal);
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

    @Override
    public double calcularTributos() {
        return getSaldo() * 0.01;
    }
}
