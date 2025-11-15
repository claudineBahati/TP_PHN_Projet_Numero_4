
public class Journal extends Document {
    private String dateParution;
    private String region;
    private String redacteurChef;
    private int nombreRubriques;
    private boolean editionSpeciale;

    public Journal() {}

    public String getDateParution() { return dateParution; }
    public void setDateParution(String dateParution) { this.dateParution = dateParution; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getRedacteurChef() { return redacteurChef; }
    public void setRedacteurChef(String redacteurChef) { this.redacteurChef = redacteurChef; }

    public int getNombreRubriques() { return nombreRubriques; }
    public void setNombreRubriques(int nombreRubriques) { this.nombreRubriques = nombreRubriques; }

    public boolean isEditionSpeciale() { return editionSpeciale; }
    public void setEditionSpeciale(boolean editionSpeciale) { this.editionSpeciale = editionSpeciale; }
}
