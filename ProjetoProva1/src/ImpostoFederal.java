public class ImpostoFederal extends Imposto {
    private int codigoReceita;

    public ImpostoFederal() {
    }

    public ImpostoFederal(double aliquota, String sigla, int codigoReceita) {
        super(aliquota, sigla);
        this.codigoReceita = codigoReceita;
    }

    @Override
    public String getEsfera() {
        return "Federal";
    }

    public int getCodigoReceita() { 
        return codigoReceita; 
    }
    
    public void setCodigoReceita(int codigoReceita) { 
        this.codigoReceita = codigoReceita; 
    }
}