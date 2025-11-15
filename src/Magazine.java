
public class Magazine extends Document {
    private int numeroEdition;
    private String periodicite;
    private String categorie;
    private String editeur;
    private int nombreArticles;

    public Magazine() {}

    public int getNumeroEdition() { return numeroEdition; }
    public void setNumeroEdition(int numeroEdition) { this.numeroEdition = numeroEdition; }

    public String getPeriodicite() { return periodicite; }
    public void setPeriodicite(String periodicite) { this.periodicite = periodicite; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public String getEditeur() { return editeur; }
    public void setEditeur(String editeur) { this.editeur = editeur; }

    public int getNombreArticles() { return nombreArticles; }
    public void setNombreArticles(int nombreArticles) { this.nombreArticles = nombreArticles; }
}
