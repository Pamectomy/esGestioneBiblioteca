import java.util.*;

public class Biblioteca {

    private int nLibri;
    private List<Autore> autori;
    private List<Libro> libri;

    public Biblioteca(int nLibri, List<Autore> autori, List<Libro> libri) {
        this.nLibri = nLibri;
        this.autori = new ArrayList<>();
        this.libri = new ArrayList<>();
    }

    public void nLibriScritti(Autore autore){
        
        for(Libro libro : autore.getLibriScritti()){
            int count = 0;
            count ++;
            System.out.println(count);
        }
    }

    public void listaLibriScritti(Autore autore){
        
        for(Libro libro : autore.getLibriScritti()){
            System.out.println(autore.getLibriScritti());
        }
    }

    // Metodi getter
    public int getnLibri() {
        return nLibri;
    }
    public List<Autore> getAutori() {
        return autori;
    }
    public List<Libro> getLibri() {
        return libri;
    }

    // Metodi setter
    public void setnLibri(int nLibri) {
        this.nLibri = nLibri;
    }
    public void setAutori(List<Autore> autori) {
        this.autori = autori;
    }
    public void setLibro(List<Libro> libri) {
        this.libri = libri;
    }
}


// Metodo che restituisce la copia più prestata di un libro (non copia fisica)