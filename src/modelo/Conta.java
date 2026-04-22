package modelo;

public abstract class Conta {
    private int numero;
    private String cliente;
    private double saldo;
    private static int contador = 101;

    public Conta(String cliente) {
        this.cliente = cliente;
        this.saldo = 0;
        this.numero = contador++;
    }

    // métodos
    public void depositar(double deposito) {
        if (deposito > 0) {
            this.saldo += deposito;
            System.out.printf("Deposito de " + deposito + " realizado com sucesso!\n");
        } else {
            System.out.println("ERRO: deposito negativo");
        }
    }

    // sacar e transferir vao ser abstrato porque vai depender da regra de saque
    public abstract boolean sacar(double valor);

    public abstract boolean transferir(double valor, Conta conta);

    // metodo toString
    @Override
    public String toString() {
        return "Conta: " + numero + " | Cliente: " + cliente + " | Saldo: " + saldo;
    }

    // get e set

    public String getCliente() {
        return cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) { // protected pra só a classe filha ter acesso
        this.saldo = saldo;
    }

    public int getNumero() {
        return numero;
    }
}
