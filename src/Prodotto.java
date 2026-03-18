public class Prodotto {
    private String nome;
    private int id;
    private double prezzo;
    private int quantita;

    public Prodotto(String nome, int id, double prezzo, int quantita) {
        this.nome = nome;
        this.id = id;
        this.prezzo = prezzo;
        this.quantita = quantita;
    }

    public int getId() { return id; }
    public double getPrezzo() { return prezzo; }
    public int getQuantita() { return quantita; }
    public String getNome() { return nome; }

    public void riduciQuantita(int q) {
        this.quantita -= q;
    }

    @Override
    public String toString() {
        return nome + " (ID: " + id + ", Prezzo: " + prezzo + ", Quantita': " + quantita + ")";
    }
}