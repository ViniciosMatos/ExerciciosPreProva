package exercicio4;

public class Ex4Run {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Vinicios", "04623321121");
        ContaBancaria conta = new ContaBancaria(13, 505.03, cliente);

        System.out.println(conta.sacar(1));
        System.out.println(conta.sacar(-2));
        System.out.println(conta.sacar(600.49));
        System.out.println(conta.depositar(20.54));
        System.out.println(conta.depositar(-100));
    }
}
