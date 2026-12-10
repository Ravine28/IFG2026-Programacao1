public class Icms extends ImpostoEstadual {
    private double reducaoBC;

    public Icms() {
    }

    public Icms(double aliquota, String uf, double reducaoBC) {
        super(aliquota, "ICMS", uf);
        this.reducaoBC = reducaoBC;
    }

    @Override
    public double calcularBC(double valor) {
        return valor - this.reducaoBC;
    }

    public double getReducaoBC() { 
        return reducaoBC; 
    }

    public void setReducaoBC(double reducaoBC) { 
        this.reducaoBC = reducaoBC; 
    }
}