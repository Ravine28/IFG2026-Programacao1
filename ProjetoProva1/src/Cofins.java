public class Cofins extends ImpostoFederal{  //mantive CamelCase
    private double descontoBase;
    
    //decidi pelo construtor pra forçar a inserção  e de forma "inalterável" uma vez que 
    //notas fiscais não podem simplismente serem anuladas
    //IMUTABILIDADE
    public Cofins(double aliquota, int codigoReceita, double descontoBase) {
        super(aliquota, "COFINS", codigoReceita);
        this.descontoBase = descontoBase;
    }

    @Override
    public double calcularBC(double valor) {
        return valor - this.descontoBase;
    }

    public double getDescontoBase(){
        return descontoBase;
    }

    public void setDescontoBase(double descontoBase) { 
        this.descontoBase = descontoBase; 
    }

}