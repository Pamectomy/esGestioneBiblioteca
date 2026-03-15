public class Socio {

    private int nTessera;
    private String nome;
    private String cognome;

    public Socio(int nTessera, String nome, String cognome) {
        this.nTessera = nTessera;
        this.nome = nome;
        this.cognome = cognome;
    }

    // Metodi getter
    public int getnTessera() {
        return nTessera;
    }
    public String getNome() {
        return nome;
    }
    public String getCognome() {
        return cognome;
    }

    // Metodi setter
    public void setnTessera(int nTessera) {
        this.nTessera = nTessera;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }
}