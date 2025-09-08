package exercicio5;

public class Celular {
    private String marca;
    private String modelo;
    private Bateria bateria;

    public Celular(String marca, String modelo, Bateria bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
    }

    public String usar(int consumo) {
        if (bateria.getPorcentagemAtual() != 0 & consumo < bateria.getPorcentagemAtual()) {

            bateria.setPorcentagemAtual(bateria.getPorcentagemAtual() - consumo);
            return bateria.getPorcentagemAtual() + "% de bateria";
        } else if (bateria.getPorcentagemAtual() != 0 & consumo >= bateria.getPorcentagemAtual()) {
            bateria.setPorcentagemAtual(0);
            return "O celular ficou sem bateria";
        } else {
            return "O celular está sem bateria";
        }

    }

    public String carregar() {
        bateria.setPorcentagemAtual(100);
        return "Celular carregado!";
    }
}
