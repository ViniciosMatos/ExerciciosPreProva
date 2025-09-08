package exercicio2;

public class Computador {
    private int memoriaRam;
    private Processador processador;

    public Computador(int memoriaRam, Processador processador){
        this.memoriaRam = memoriaRam;
        this.processador = processador;
    }

    public String detalhes(){
        return "O computador possui: " + memoriaRam + "GB RAM e um processador " + processador;
    }

    public Processador getProcessador() {
        return processador;
    }

    public void setProcessador(Processador processador) {
        this.processador = processador;
    }

    public int getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }


    @Override
    public String toString() {
        return "Computador{" +
                "memoriaRam=" + memoriaRam +
                ", processador=" + processador.toString() +
                '}';
    }
}
