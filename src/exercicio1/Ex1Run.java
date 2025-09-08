package exercicio1;

public class Ex1Run {
    public static void main(String[] args) {
        Autor autor = new Autor("Vinicios", "Brasileiro");
        Livro livro = new Livro("Pequeno Principe", 1990, autor);

        System.out.println(livro.descricao());
    }
}
