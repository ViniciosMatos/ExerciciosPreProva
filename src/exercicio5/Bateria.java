package exercicio5;

import javax.print.attribute.standard.NumberOfDocuments;

public class Bateria {
    private double capacidadeMah;
    private int porcentagemAtual;

    public Bateria(double capacidadeMah, int porcentagemAtual){
        this.capacidadeMah = capacidadeMah;
        this.porcentagemAtual = porcentagemAtual;
    }

    public double getCapacidadeMah() {
        return capacidadeMah;
    }

    public void setCapacidadeMah(double capacidadeMah) {
        this.capacidadeMah = capacidadeMah;
    }

    public int getPorcentagemAtual(){
        return porcentagemAtual;
    }

    public void setPorcentagemAtual(int porcentagemAtual){
        this.porcentagemAtual = porcentagemAtual;
    }
}
