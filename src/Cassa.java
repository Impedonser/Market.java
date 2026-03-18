public class Cassa {
    private Utente utente;
    private Magazzino magazzino;

    public Cassa(Utente utente, Magazzino magazzino) {
        this.utente = utente;
        this.magazzino = magazzino;
    }

    public void acquisto(int id, int quantita) {
        Prodotto p = magazzino.trovaProdotto(id);

        if (p == null) {
            System.out.println("Prodotto non trovato!");
            return;
        }

        if (!magazzino.disponibile(id, quantita)) {
            System.out.println("Quantità insufficiente!");
            return;
        }

        double totale = p.getPrezzo() * quantita;

        if (utente.getSaldo() < totale) {
            System.out.println("Saldo insufficiente!");
            return;
        }

        utente.paga(totale);
        p.riduciQuantita(quantita);

        System.out.println("Acquisto completato!");
        System.out.println("Saldo rimasto: " + utente.getSaldo());
    }
}