
public class Livre extends Document {
    private int nombrePages;
    private String genre;
    private String langue;
    private String isbn;
    private String resume;

    public Livre() {}

    public int getNombrePages() { return nombrePages; }
    public void setNombrePages(int nombrePages) { this.nombrePages = nombrePages; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getLangue() { return langue; }
    public void setLangue(String langue) { this.langue = langue; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getResume() { return resume; }
    public void setResume(String resume) { this.resume = resume; }
}
