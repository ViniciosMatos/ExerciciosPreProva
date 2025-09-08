package exercicio3;

public class Ex3Run {
    public static void main(String[] args) {
        Diretor diretor = new Diretor("André", 20f);
        Escola escola = new Escola("José de Quadros", "Rua gustavo Raupp, 800", diretor);

        System.out.println(escola.apresentarEscola());

    }

}
