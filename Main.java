import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.text.*;
import javafx.stage.*;
import javafx.scene.effect.DropShadow;
import java.util.List;

public class Main extends Application {

    // ── Palette de couleurs ─────────────────────────────────────────────
    private static final String C_BG        = "#F0F4FF";
    private static final String C_PRIMARY   = "#6C63FF";
    private static final String C_SECONDARY = "#FF6584";
    private static final String C_ACCENT    = "#43E97B";
    private static final String C_CARD      = "#FFFFFF";
    private static final String C_TEXT      = "#2D2D5E";
    private static final String C_MUTED     = "#8888AA";

    // ── Données ─────────────────────────────────────────────────────────
    private Client client = new Client(1, "Alice Dupont", "alice@email.com");
    private Produit[] catalogue = {
        new Produit(1, "Clavier mécanique",  89.99, 10, "⌨"),
        new Produit(2, "Souris sans fil",    45.00,  5, "🖱"),
        new Produit(3, "Écran 24 pouces",   199.99,  3, "🖥"),
        new Produit(4, "Câble USB-C",         9.99, 20, "🔌"),
        new Produit(5, "Casque audio",       75.00,  8, "🎧"),
        new Produit(6, "Webcam HD",          59.99,  6, "📷"),
    };

    // ── UI refs ─────────────────────────────────────────────────────────
    private VBox     panierBox;
    private Label    totalLabel;
    private Label    panierVideLabel;

    @Override
    public void start(Stage stage) {
        stage.setTitle("ShopLite 🛒");

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + C_BG + ";");

        // Header
        root.setTop(buildHeader());

        // Centre : catalogue + panier côte à côte
        HBox centre = new HBox(24);
        centre.setPadding(new Insets(24));
        centre.getChildren().addAll(buildCatalogue(), buildPanier());
        HBox.setHgrow(centre.getChildren().get(0), Priority.ALWAYS);
        root.setCenter(centre);

        Scene scene = new Scene(root, 1000, 680);
        stage.setScene(scene);
        stage.setMinWidth(800);
        stage.setMinHeight(550);
        stage.show();
    }

    // ── HEADER ──────────────────────────────────────────────────────────
    private HBox buildHeader() {
        HBox header = new HBox();
        header.setPadding(new Insets(18, 28, 18, 28));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setStyle("-fx-background-color: " + C_PRIMARY + ";");

        DropShadow shadow = new DropShadow(8, Color.web("#0002"));
        header.setEffect(shadow);

        Label logo = new Label("🛒  ShopLite");
        logo.setFont(Font.font("System", FontWeight.BOLD, 24));
        logo.setTextFill(Color.WHITE);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label user = new Label("👤  " + client.getNom());
        user.setFont(Font.font("System", 14));
        user.setTextFill(Color.web("#E0E0FF"));

        header.getChildren().addAll(logo, spacer, user);
        return header;
    }

    // ── CATALOGUE ───────────────────────────────────────────────────────
    private ScrollPane buildCatalogue() {
        VBox container = new VBox(16);
        container.setPadding(new Insets(4, 4, 4, 4));

        Label titre = new Label("Catalogue");
        titre.setFont(Font.font("System", FontWeight.BOLD, 20));
        titre.setTextFill(Color.web(C_TEXT));
        container.getChildren().add(titre);

        // Grille 2 colonnes
        GridPane grid = new GridPane();
        grid.setHgap(16);
        grid.setVgap(16);

        int col = 0, row = 0;
        for (Produit p : catalogue) {
            grid.add(buildProductCard(p), col, row);
            col++;
            if (col == 2) { col = 0; row++; }
        }

        container.getChildren().add(grid);

        ScrollPane scroll = new ScrollPane(container);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        scroll.setPadding(new Insets(0));
        HBox.setHgrow(scroll, Priority.ALWAYS);
        return scroll;
    }

    private VBox buildProductCard(Produit p) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(16));
        card.setPrefWidth(210);
        card.setStyle(
            "-fx-background-color: " + C_CARD + ";" +
            "-fx-background-radius: 16;" +
            "-fx-border-radius: 16;"
        );

        DropShadow shadow = new DropShadow(10, Color.web("#6C63FF22"));
        card.setEffect(shadow);

        // Emoji grand
        Label emoji = new Label(p.getEmoji());
        emoji.setFont(Font.font(36));
        emoji.setAlignment(Pos.CENTER);
        emoji.setMaxWidth(Double.MAX_VALUE);

        // Nom
        Label nom = new Label(p.getNom());
        nom.setFont(Font.font("System", FontWeight.BOLD, 14));
        nom.setTextFill(Color.web(C_TEXT));
        nom.setWrapText(true);

        // Prix
        Label prix = new Label(String.format("%.2f €", p.getPrix()));
        prix.setFont(Font.font("System", FontWeight.BOLD, 18));
        prix.setTextFill(Color.web(C_PRIMARY));

        // Stock
        Label stock = new Label("Stock : " + p.getStock());
        stock.setFont(Font.font("System", 12));
        stock.setTextFill(Color.web(C_MUTED));

        // Bouton Ajouter
        Button btn = new Button("+ Ajouter au panier");
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setFont(Font.font("System", FontWeight.BOLD, 13));
        btn.setStyle(
            "-fx-background-color: " + C_PRIMARY + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 10;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 8 12 8 12;"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: #5a52e0;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 10;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 8 12 8 12;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: " + C_PRIMARY + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 10;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 8 12 8 12;"
        ));
        btn.setOnAction(e -> {
            if (p.isDisponible()) {
                client.getPanier().ajouterProduit(p);
                stock.setText("Stock : " + p.getStock());
                rafraichirPanier();
                animerBouton(btn);
            } else {
                btn.setText("Rupture de stock");
                btn.setStyle(
                    "-fx-background-color: #ccc;" +
                    "-fx-text-fill: #666;" +
                    "-fx-background-radius: 10;" +
                    "-fx-padding: 8 12 8 12;"
                );
                btn.setDisable(true);
            }
        });

        card.getChildren().addAll(emoji, nom, prix, stock, btn);
        return card;
    }

    // ── PANIER ──────────────────────────────────────────────────────────
    private VBox buildPanier() {
        VBox container = new VBox(12);
        container.setPrefWidth(280);
        container.setMinWidth(240);
        container.setPadding(new Insets(20));
        container.setStyle(
            "-fx-background-color: " + C_CARD + ";" +
            "-fx-background-radius: 20;"
        );
        DropShadow shadow = new DropShadow(14, Color.web("#6C63FF33"));
        container.setEffect(shadow);

        Label titre = new Label("🛒  Mon Panier");
        titre.setFont(Font.font("System", FontWeight.BOLD, 18));
        titre.setTextFill(Color.web(C_TEXT));

        Separator sep = new Separator();

        panierVideLabel = new Label("Votre panier est vide.");
        panierVideLabel.setTextFill(Color.web(C_MUTED));
        panierVideLabel.setFont(Font.font("System", 13));
        panierVideLabel.setVisible(true);

        panierBox = new VBox(6);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Separator sep2 = new Separator();

        totalLabel = new Label("Total : 0,00 €");
        totalLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
        totalLabel.setTextFill(Color.web(C_PRIMARY));

        Button btnCommander = new Button("✔  Commander");
        btnCommander.setMaxWidth(Double.MAX_VALUE);
        btnCommander.setFont(Font.font("System", FontWeight.BOLD, 15));
        btnCommander.setStyle(
            "-fx-background-color: " + C_ACCENT + ";" +
            "-fx-text-fill: " + C_TEXT + ";" +
            "-fx-background-radius: 12;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 12 0 12 0;"
        );
        btnCommander.setOnAction(e -> passerCommande());

        container.getChildren().addAll(
            titre, sep, panierVideLabel, panierBox,
            spacer, sep2, totalLabel, btnCommander
        );
        return container;
    }

    private void rafraichirPanier() {
        panierBox.getChildren().clear();
        List<Produit> produits = client.getPanier().getProduits();

        panierVideLabel.setVisible(produits.isEmpty());

        for (Produit p : produits) {
            HBox ligne = new HBox(8);
            ligne.setAlignment(Pos.CENTER_LEFT);

            Label emo = new Label(p.getEmoji());
            emo.setFont(Font.font(16));

            Label nom = new Label(p.getNom());
            nom.setFont(Font.font("System", 13));
            nom.setTextFill(Color.web(C_TEXT));
            nom.setMaxWidth(130);
            HBox.setHgrow(nom, Priority.ALWAYS);

            Label prix = new Label(String.format("%.2f€", p.getPrix()));
            prix.setFont(Font.font("System", FontWeight.BOLD, 13));
            prix.setTextFill(Color.web(C_PRIMARY));

            Button suppr = new Button("✕");
            suppr.setStyle(
                "-fx-background-color: " + C_SECONDARY + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;" +
                "-fx-font-size: 11;" +
                "-fx-padding: 2 6 2 6;"
            );
            suppr.setOnAction(e -> {
                client.getPanier().retirerProduit(p);
                rafraichirPanier();
            });

            ligne.getChildren().addAll(emo, nom, prix, suppr);
            panierBox.getChildren().add(ligne);
        }

        totalLabel.setText(String.format("Total : %.2f €",
            client.getPanier().calculerTotal()));
    }

    // ── COMMANDE + FACTURE ──────────────────────────────────────────────
    private void passerCommande() {
        if (client.getPanier().estVide()) {
            Alert alert = new Alert(Alert.AlertType.WARNING,
                "Votre panier est vide !", ButtonType.OK);
            alert.setHeaderText(null);
            alert.setTitle("Panier vide");
            alert.showAndWait();
            return;
        }

        Commande commande = client.passerCommande();
        Facture  facture  = new Facture(commande);
        rafraichirPanier();
        afficherFacture(facture);
    }

    private void afficherFacture(Facture f) {
        Stage win = new Stage();
        win.setTitle("Facture " + f.getNumero());
        win.initModality(Modality.APPLICATION_MODAL);

        VBox root = new VBox(14);
        root.setPadding(new Insets(32));
        root.setStyle("-fx-background-color: " + C_BG + ";");
        root.setPrefWidth(420);

        // Titre facture
        Label titre = new Label("🧾  Facture");
        titre.setFont(Font.font("System", FontWeight.BOLD, 26));
        titre.setTextFill(Color.web(C_PRIMARY));

        // Carte infos
        VBox carte = new VBox(10);
        carte.setPadding(new Insets(20));
        carte.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 16;"
        );
        DropShadow sh = new DropShadow(12, Color.web("#6C63FF22"));
        carte.setEffect(sh);

        carte.getChildren().addAll(
            infoPair("N° Facture",  f.getNumero()),
            infoPair("Date",        f.getDate().toString()),
            infoPair("Client",      f.getCommande().getClient().getNom()),
            infoPair("Email",       f.getCommande().getClient().getEmail()),
            new Separator()
        );

        // Articles
        Label articlesLabel = new Label("Articles");
        articlesLabel.setFont(Font.font("System", FontWeight.BOLD, 14));
        articlesLabel.setTextFill(Color.web(C_TEXT));
        carte.getChildren().add(articlesLabel);

        for (Produit p : f.getCommande().getProduits()) {
            HBox row = new HBox();
            Label pNom = new Label(p.getEmoji() + "  " + p.getNom());
            pNom.setFont(Font.font("System", 13));
            pNom.setTextFill(Color.web(C_TEXT));
            Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS);
            Label pPrix = new Label(String.format("%.2f €", p.getPrix()));
            pPrix.setFont(Font.font("System", FontWeight.BOLD, 13));
            pPrix.setTextFill(Color.web(C_PRIMARY));
            row.getChildren().addAll(pNom, sp, pPrix);
            carte.getChildren().add(row);
        }

        carte.getChildren().add(new Separator());

        // Totaux
        carte.getChildren().addAll(
            totalPair("Montant HT",  String.format("%.2f €", f.getMontantHT()),  C_MUTED),
            totalPair("TVA (20%)",   String.format("%.2f €", f.getTva()),         C_MUTED),
            totalPair("Total TTC",   String.format("%.2f €", f.getMontantTTC()),  C_PRIMARY)
        );

        // Merci
        Label merci = new Label("Merci pour votre achat ! 🎉");
        merci.setFont(Font.font("System", FontWeight.BOLD, 15));
        merci.setTextFill(Color.web(C_ACCENT));
        merci.setAlignment(Pos.CENTER);
        merci.setMaxWidth(Double.MAX_VALUE);

        Button fermer = new Button("Fermer");
        fermer.setMaxWidth(Double.MAX_VALUE);
        fermer.setFont(Font.font("System", FontWeight.BOLD, 14));
        fermer.setStyle(
            "-fx-background-color: " + C_PRIMARY + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 12;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 10 0 10 0;"
        );
        fermer.setOnAction(e -> win.close());

        root.getChildren().addAll(titre, carte, merci, fermer);

        Scene scene = new Scene(root);
        win.setScene(scene);
        win.showAndWait();
    }

    // ── Helpers UI ──────────────────────────────────────────────────────
    private HBox infoPair(String cle, String valeur) {
        HBox row = new HBox(8);
        Label k = new Label(cle + " :");
        k.setFont(Font.font("System", 13));
        k.setTextFill(Color.web(C_MUTED));
        k.setMinWidth(100);
        Label v = new Label(valeur);
        v.setFont(Font.font("System", FontWeight.BOLD, 13));
        v.setTextFill(Color.web(C_TEXT));
        row.getChildren().addAll(k, v);
        return row;
    }

    private HBox totalPair(String cle, String valeur, String couleur) {
        HBox row = new HBox();
        Label k = new Label(cle);
        k.setFont(Font.font("System", FontWeight.BOLD, 14));
        k.setTextFill(Color.web(C_TEXT));
        Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS);
        Label v = new Label(valeur);
        v.setFont(Font.font("System", FontWeight.BOLD, 14));
        v.setTextFill(Color.web(couleur));
        row.getChildren().addAll(k, sp, v);
        return row;
    }

    private void animerBouton(Button btn) {
        String original = btn.getText();
        btn.setText("✔ Ajouté !");
        btn.setStyle(
            "-fx-background-color: " + C_ACCENT + ";" +
            "-fx-text-fill: " + C_TEXT + ";" +
            "-fx-background-radius: 10;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 8 12 8 12;"
        );
        new Thread(() -> {
            try { Thread.sleep(900); } catch (Exception ignored) {}
            javafx.application.Platform.runLater(() -> {
                btn.setText(original);
                btn.setStyle(
                    "-fx-background-color: " + C_PRIMARY + ";" +
                    "-fx-text-fill: white;" +
                    "-fx-background-radius: 10;" +
                    "-fx-cursor: hand;" +
                    "-fx-padding: 8 12 8 12;"
                );
            });
        }).start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
