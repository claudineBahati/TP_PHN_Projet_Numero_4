
public class Disque extends Document {
    private int dureeMinutes;
    private String artiste;
    private String format;
    private String genreMusical;
    private int nombrePistes;

    public Disque() {}

    public int getDureeMinutes() { return dureeMinutes; }
    public void setDureeMinutes(int dureeMinutes) { this.dureeMinutes = dureeMinutes; }

    public String getArtiste() { return artiste; }
    public void setArtiste(String artiste) { this.artiste = artiste; }

    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }

    public String getGenreMusical() { return genreMusical; }
    public void setGenreMusical(String genreMusical) { this.genreMusical = genreMusical; }

    public int getNombrePistes() { return nombrePistes; }
    public void setNombrePistes(int nombrePistes) { this.nombrePistes = nombrePistes; }
}
