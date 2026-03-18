import java.util.ArrayList;

public class Magazzino {
    private ArrayList<Prodotto> prodotti = new ArrayList<>();

    public void aggiungiProdotto(Prodotto p) {
        prodotti.add(p);
    }

    public Prodotto trovaProdotto(int id) {
        for (Prodotto p : prodotti) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public boolean disponibile(int id, int q) {
        Prodotto p = trovaProdotto(id);
        if (p == null) return false;

        return p.getQuantita() >= q;
    }

    public void stampaProdotti() {
        for (Prodotto p : prodotti) {
            System.out.println(p);
        }
    }
}