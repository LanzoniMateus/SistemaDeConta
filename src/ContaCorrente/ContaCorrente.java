package ContaCorrente;

import Conta.Conta;

public class ContaCorrente extends Conta {
    private double limite;

    public ContaCorrente(String numero, double saldo, double limite) {
        super(numero, saldo);
        this.limite = limite;
    }

    public double getSaldoDisponivel() {
        return saldo + limite;
    }

    @Override
    public String toString() {
        String aux = super.toString();
        aux += "Limite: R$ " + String.format("%.2f", limite) + "\n";
        return aux;
    }
}
