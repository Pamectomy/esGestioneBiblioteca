public class CopiaFisica {

    private int nCopie;
    private String codiceInventario;
    private String statoConservazione;

    public CopiaFisica(int nCopie, String codiceInventario, String statoConservazione) {
        this.nCopie = nCopie;
        this.codiceInventario = codiceInventario;
        this.statoConservazione = statoConservazione;
    }

    // Metodi getter
    public int getnCopie() {
        return nCopie;
    }
    public String getCodiceInventario() {
        return codiceInventario;
    }
    public String getStatoConservazione() {
        return statoConservazione;
    }

    // Metodi setter
    public void setnCopie(int nCopie) {
        this.nCopie = nCopie;
    }
    public void setCodiceInventario(String codiceInventario) {
        this.codiceInventario = codiceInventario;
    }
    public void setStatoConservazione(String statoConservazione) {
        this.statoConservazione = statoConservazione;
    }
}
