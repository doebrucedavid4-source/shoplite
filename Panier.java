import java.util.ArrayList;
import java.util.List;

public class Panier {

    private List<Produit> produits = new ArrayList<>();

    public void ajouterProduit(Produit p) {
        if (p.isDisponible()) produits.add(p);
    }

    public void retirerProduit(Produit p) {
        produits.remove(p);
    }

    public double calculerTotal() {
        double total = 0;
        for (Produit p : produits) total += p.getPrix();
        return total;
    }

    public void vider() { produits.clear(); }

    public List<Produit> getProduits() { return produits; }

    public boolean estVide() { return produits.isEmpty(); }
}
