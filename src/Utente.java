public class Utente {
    private String nome;
    private double saldo;

    public Utente(String nome, double saldo) {
        this.nome = nome;
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }
    public void paga(double importo) {
        saldo -= importo;
    }
    public String getNome() {
        return nome;
    }
}