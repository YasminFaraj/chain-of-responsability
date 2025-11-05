public class Consumidor {
    private String nome;
    private double valorSolicitado;

    public Consumidor(String nome, double valorSolicitado) {
        this.nome = nome;
        this.valorSolicitado = valorSolicitado;
    }

    public String getNome() {
        return nome;
    }

    public double getValorSolicitado() {
        return valorSolicitado;
    }
}
