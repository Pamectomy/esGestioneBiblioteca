import java.util.*;

public class Autore {

    private String nome;
    private String cognome;
    private String nazionalita;
    private List<Libro> libriScritti;

    public Autore(String nome, String cognome, String nazionalita, List<Libro> libriScritti) {
        this.nome = nome;
        this.cognome = cognome;
        this.nazionalita = nazionalita;
        this.libriScritti = new ArrayList<>();
    }

    // Metodi getter
    public String getNome() {
        return nome;
    }
    public String getCognome() {
        return cognome;
    }
    public String getNazionalita() {
        return nazionalita;
    }
    public List<Libro> getLibriScritti() {
        return libriScritti;
    }

    // Metodi setter
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }
    public void setNazionalita(String nazionalita) {
        this.nazionalita = nazionalita;
    }
    public void setLibriScritti(List<Libro> libriScritti) {
        this.libriScritti = libriScritti;
    }
}
