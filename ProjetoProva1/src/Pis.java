public class Pis extends ImpostoFederal {

    public Pis() {
    }

    public Pis(double aliquota, int codigoReceita) {
        super(aliquota, "PIS", codigoReceita);
    }

    @Override
    public double calcularBC(double valor) {
        return valor; 
    }
}