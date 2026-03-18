import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Magazzino magazzino = new Magazzino();

        // prodotti disponibili
        magazzino.aggiungiProdotto(new Prodotto("Pane", 1, 1.5, 10));
        magazzino.aggiungiProdotto(new Prodotto("Latte", 2, 2.0, 5));
        magazzino.aggiungiProdotto(new Prodotto("Pasta", 3, 1.2, 20));

        System.out.print("Nome utente: ");
        String nome = scanner.nextLine();

        System.out.print("Saldo disponibile: ");
        double saldo = scanner.nextDouble();

        Utente utente = new Utente(nome, saldo);
        Cassa cassa = new Cassa(utente, magazzino);

        System.out.println("\n--- PRODOTTI ---");
        magazzino.stampaProdotti();

        System.out.print("\nID prodotto: ");
        int id = scanner.nextInt();

        System.out.print("Quantità: ");
        int quantita = scanner.nextInt();

        cassa.acquisto(id, quantita);
    }
}