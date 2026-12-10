import java.util.ArrayList;
import java.util.List;

public class NotaFiscal {
    private int id;
    private String numeroNota;
    private double valorOperacao;
    private List<Imposto> impostos;

    public NotaFiscal() {
        this.impostos = new ArrayList<>();
    }

    //construtor --> atributos
    public NotaFiscal(int id, String numeroNota, double valorOperacao) {
        this.id = id;
        this.numeroNota = numeroNota;
        this.valorOperacao = valorOperacao;
        this.impostos = new ArrayList<>();
    }

    //métodos
    public void adicionar(Imposto imposto) {
        this.impostos.add(imposto);
    }

    public double getTotalImpostoEstadual() {
        double total = 0;
        for (Imposto imp : impostos) {
            if (imp.getEsfera().equals("Estadual")) {
                total += imp.calcularValor(this.valorOperacao);
            }
        }
        return total;
    }

    public double getTotalFederais() {
        double total = 0;
        for (Imposto imp : impostos) {
            if (imp.getEsfera().equals("Federal")) {
                total += imp.calcularValor(this.valorOperacao);
            }
        }
        return total;
    }

    public void imprimirValores() {
        System.out.println("========================================");
        System.out.println("Nota Fiscal: " + numeroNota);
        System.out.println("Valor da Operacao: R$ " + valorOperacao);
        System.out.println("========================================");
        
        for (Imposto imp : impostos) {
            double baseCalculo = imp.calcularBC(this.valorOperacao);
            double valorApurado = imp.calcularValor(this.valorOperacao);
            
            System.out.println("Imposto: " + imp.getSigla() + " | Esfera: " + imp.getEsfera());
            System.out.println("Base de Calculo: R$ " + baseCalculo + " | Valor Apurado: R$ " + valorApurado);
            System.out.println("----------------------------------------");
        }
        
        System.out.println("Total Impostos Estaduais: R$ " + getTotalImpostoEstadual());
        System.out.println("Total Impostos Federais: R$ " + getTotalFederais());
        System.out.println("========================================");
    }

    //getters e setters de id, numeroNota e valorOperacao
    public int getId() { 
        return id; 
    }

    public void setId(int id) { 
        this.id = id; 
    }
    
    public String getNumeroNota() { 
        return numeroNota; 
    }

    public void setNumeroNota(String numeroNota) { 
        this.numeroNota = numeroNota; 
    }
    
    public double getValorOperacao() { 
        return valorOperacao; 
    }

    public void setValorOperacao(double valorOperacao) { 
        this.valorOperacao = valorOperacao; 
    }
}