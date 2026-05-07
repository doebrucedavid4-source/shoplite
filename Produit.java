public class Produit {

    private int    id;
    private String nom;
    private double prix;
    private int    stock;
    private String emoji;   // icone visuelle dans l'interface

    public Produit(int id, String nom, double prix, int stock, String emoji) {
        this.id    = id;
        this.nom   = nom;
        this.prix  = prix;
        this.stock = stock;
        this.emoji = emoji;
    }

    public int    getId()    { return id; }
    public String getNom()   { return nom; }
    public double getPrix()  { return prix; }
    public int    getStock() { return stock; }
    public String getEmoji() { return emoji; }

    public boolean isDisponible() { return stock > 0; }

    public void reduireStock(int q) {
        if (q <= stock) stock -= q;
    }

    @Override
    public String toString() {
        return nom;
    }
}
