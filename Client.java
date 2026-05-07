public class Client {

    private int    id;
    private String nom;
    private String email;
    private Panier panier;

    public Client(int id, String nom, String email) {
        this.id     = id;
        this.nom    = nom;
        this.email  = email;
        this.panier = new Panier();
    }

    public int    getId()     { return id; }
    public String getNom()    { return nom; }
    public String getEmail()  { return email; }
    public Panier getPanier() { return panier; }

    public Commande passerCommande() {
        if (panier.estVide()) return null;
        Commande c = new Commande(this);
        panier.vider();
        return c;
    }
}
