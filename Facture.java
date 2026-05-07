import java.time.LocalDate;

public class Facture {

    private static int compteur = 1000;
    private static final double TAUX_TVA = 0.20;

    private String    numero;
    private Commande  commande;
    private LocalDate date;
    private double    montantHT;
    private double    tva;
    private double    montantTTC;

    public Facture(Commande commande) {
        this.numero     = "FAC-" + (++compteur);
        this.commande   = commande;
        this.date       = LocalDate.now();
        this.montantTTC = commande.getTotal();
        this.montantHT  = montantTTC / (1 + TAUX_TVA);
        this.tva        = montantTTC - montantHT;
    }

    public String   getNumero()     { return numero; }
    public Commande getCommande()   { return commande; }
    public LocalDate getDate()      { return date; }
    public double   getMontantHT()  { return montantHT; }
    public double   getTva()        { return tva; }
    public double   getMontantTTC() { return montantTTC; }
}
