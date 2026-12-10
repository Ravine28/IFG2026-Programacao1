public class Imposto { //superclass
    private double aliquota;
    private String sigla;

    public Imposto() { //fiquei na duvida se mantinha esse construtor vazio uma vez que imposto não é algo que possa ser alterado, mas por ter o método "alterar" eu mantive. Na vida real se tivesse que manter, eu implementaria hierarquia de acesso ao método de alteração
    }

    public Imposto(double aliquota, String sigla) {
        this.aliquota = aliquota;
        this.sigla = sigla;
    }

    public void salvar() {
        System.out.println("Salvando o imposto " + getSigla() + "...");
    }

    public void alterar() {
        System.out.println("Alterando o imposto " + getSigla() + "...");
    }

    public void excluir() {
        System.out.println("Excluindo o imposto " + getSigla() + "...");
    }

    public void pesquisar() {
        System.out.println("Pesquisando o imposto " + getSigla() + "...");
    }

    //métodos que serão usados pelas classes ImpostoEstadual, ImpostoFederal, Icms, Pis e Cofins
    public double calcularBC(double valor) {
        return 0.0;
    }

    public double calcularValor(double valor) {
    //base de cálculo * (aliquota / 100) --> porcentagem
        return calcularBC(valor) * (this.aliquota / 100.0);
    }

    public String getEsfera() {
        return "Esfera"; 
    }

    //atributos sendo instanciados
    public double getAliquota() { 
        return aliquota; 
      }

    public void setAliquota(double aliquota) { 
        this.aliquota = aliquota; 
    }

    public String getSigla() { 
        return sigla; 
    }

    public void setSigla(String sigla) { 
        this.sigla = sigla; 
    }
}