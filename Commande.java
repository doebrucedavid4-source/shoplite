import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Commande {

    private static int compteur = 1;

    private int           id;
    private Client        client;
    private List<Produit> produits;
    private double        total;
    private LocalDate     date;

    public Commande(Client client) {
        this.id       = compteur++;
        this.client   = client;
        this.date     = LocalDate.now();
        this.produits = new ArrayList<>(client.getPanier().getProduits());
        this.total    = client.getPanier().calculerTotal();
        for (Produit p : produits) p.reduireStock(1);
    }

    public int           getId()       { return id; }
    public Client        getClient()   { return client; }
    public List<Produit> getProduits() { return produits; }
    public double        getTotal()    { return total; }
    public LocalDate     getDate()     { return date; }
}
