import java.util.*;

public class Libro {

    private String isbn;
    private String titolo;
    private List<Autore> autori;
    private String editore;

    public Libro(String isbn, String titolo, String autore, String editore){

        this.isbn = isbn;
        this.titolo = titolo;
        this.autori = new ArrayList<>();
        this.editore = editore;
    }

    // Metodi getter
    public String getIsbn() {
        return isbn;
    }
    public String getTitolo() {
        return titolo;
    }
    public List<Autore> getAutori() {
        return autori;
    }
    public String getEditore() {
        return editore;
    }

    // Metodi setter
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }
    public void setAutori(List<Autore> autori) {
        this.autori = autori;
    }
    public void setEditore(String editore) {
        this.editore = editore;
    }
}