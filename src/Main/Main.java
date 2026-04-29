package Main;

import Conta.Conta;
import ContaCorrente.ContaCorrente;
import ContaPoupanca.ContaPoupanca;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Conta> lista = new ArrayList<>();
        lista.add(new ContaCorrente("1", 5000, 25000));
        lista.add(new ContaPoupanca("2", 5000, 10));

        for (Conta c : lista) {
            c.depositar(2000);
            System.out.println(c);
            System.out.println(c.getSaldoDisponivel());
            System.out.println();
        }

        for (Conta c : lista) {
            if (c instanceof ContaPoupanca) {
                ((ContaPoupanca) c).aplicarRendimento();
            }
        }

        for (Conta c : lista){
            System.out.println(c);
            System.out.println();
        }
    }
}
