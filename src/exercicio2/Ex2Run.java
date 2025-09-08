package exercicio2;

public class Ex2Run {
    public static void main(String[] args) {
        Processador processador = new Processador("intel", 2.4f);
        Computador computador = new Computador(16, processador);

        System.out.println(computador.detalhes());

    }
}
