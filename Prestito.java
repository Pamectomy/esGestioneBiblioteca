public class Prestito {

    private String dataInizioPrest;
    private String dataFinePrest;
    private String dataRestituzione;

    public Prestito(String dataInizioPrest, String dataFinePrest, String dataRestituzione) {
        this.dataInizioPrest = dataInizioPrest;
        this.dataFinePrest = dataFinePrest;
        this.dataRestituzione = dataRestituzione;
    }

    // Metodi getter
    public String getDataInizioPrest() {
        return dataInizioPrest;
    }
    public String getDataFinePrest() {
        return dataFinePrest;
    }
    public String getDataRestituzione() {
        return dataRestituzione;
    }

    // Metodi setter
    public void setDataInizioPrest(String dataInizioPrest) {
        this.dataInizioPrest = dataInizioPrest;
    }
    public void setDataFinePrest(String dataFinePrest) {
        this.dataFinePrest = dataFinePrest;
    }
    public void setDataRestituzione(String dataRestituzione) {
        this.dataRestituzione = dataRestituzione;
    }
}
