package exercicio4;

public class ContaBancaria {
    private int numeroConta;
    private double saldo;
    private Cliente cliente;

    public ContaBancaria(int numeroConta, double saldo, Cliente cliente) {
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.cliente = cliente;
    }

    public String depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            return "Depósito feito";
        }else {
            return "Valor inválido";
        }
    }

    public String sacar(double valor) {
        if (valor < 0) {
            return "imposível sacar números negativos";
        } else if (valor > saldo) {
            return "Não possui saldo suficiente";
        } else{
            saldo -= valor;
            return "saque realizado";
        }
    }
}
