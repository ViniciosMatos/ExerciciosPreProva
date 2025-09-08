package exercicio5;

public class Ex5Run {
    public static void main(String[] args) {
        Bateria bateria = new Bateria(100,100);
        Celular celular = new Celular("Sansung", "Galaxy A2000", bateria);

        System.out.println(celular.carregar());
        System.out.println(celular.usar(100));
        System.out.println(celular.carregar());
        System.out.println(celular.usar(99
        ));
        System.out.println(celular.usar(2));
        System.out.println(celular.carregar());
        System.out.println(celular.usar(100));
        System.out.println(celular.usar(1));

    }
}
