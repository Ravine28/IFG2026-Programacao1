public class ImpostoEstadual extends Imposto {
    private String uf;

    public ImpostoEstadual() {
    }

    public ImpostoEstadual(double aliquota, String sigla, String uf) {
        super(aliquota, sigla);
        this.uf = uf;
    }

    @Override
    public String getEsfera() {
        return "Estadual";
    }

    public String getUf() { 
        return uf; 
    }

    public void setUf(String uf) { 
        this.uf = uf; 
    }
}