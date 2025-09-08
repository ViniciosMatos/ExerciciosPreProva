package exercicio2;

public class Processador {
    private String marca;
    private float velocidadeGhz;

    public Processador(String marca, float velocidadeGhz){
        this.marca = marca;
        this.velocidadeGhz = velocidadeGhz;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public float getVelocidadeGhz() {
        return velocidadeGhz;
    }

    public void setVelocidadeGhz(float velocidadeGhz) {
        this.velocidadeGhz = velocidadeGhz;
    }

    @Override
    public String toString() {
        return "Processador{" +
                "marca='" + marca + '\'' +
                ", velocidadeGhz=" + velocidadeGhz +
                '}';
    }
}
