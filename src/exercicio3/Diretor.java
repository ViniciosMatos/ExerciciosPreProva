package exercicio3;

public class Diretor {
    private String nome;
    private Float tempoDeServico;

    public Diretor(String nome, Float tempoDeServico){
        this.nome= nome;
        this.tempoDeServico = tempoDeServico;
    }

    public String getNome(){
        return nome;
    }

    public Float getTempoDeServico(){
        return tempoDeServico;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTempoDeServico(Float tempoDeServico) {
        this.tempoDeServico = tempoDeServico;
    }
}
