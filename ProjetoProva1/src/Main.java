public class Main {
    public static void main(String[] args) {
        
        //criando a nota fiscal de R$ 10.000,00
        NotaFiscal nf = new NotaFiscal(1, "NF-00123", 10000.00);

        //criando os impostos com as alíquotas: ICMS 12%, PIS 1.65%, COFINS 7.6%
        //desconto/redução na base = 0.0
        Icms icms = new Icms(12.0, "GO", 0.0);
        Pis pis = new Pis(1.65, 1010);
        Cofins cofins = new Cofins(7.6, 2020, 0.0);

        //adicionando os objetos na nota
        nf.adicionar(icms);
        nf.adicionar(pis);
        nf.adicionar(cofins);

        //exibindo todos os cálculos formatados
        nf.imprimirValores();
    }
}