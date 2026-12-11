package model;
/**
 * Composição: um capítulo só existe dentro de um livro (lista "capitulos" na
 * classe Livro). Não possui tela de cadastro independente na TelaPrincipal.
 */
public class Capitulo {
    private int id;
    private int numero;
    private String titulo;
    private int paginaInicial;
    private int paginaFinal;
    private String resumo;

    public Capitulo() {
    }

    public Capitulo(int id, int numero, String titulo, int paginaInicial, int paginaFinal, String resumo) {
        this.id = id;
        this.numero = numero;
        this.titulo = titulo;
        this.paginaInicial = paginaInicial;
        this.paginaFinal = paginaFinal;
        this.resumo = resumo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getPaginaInicial() {
        return paginaInicial;
    }

    public void setPaginaInicial(int paginaInicial) {
        this.paginaInicial = paginaInicial;
    }

    public int getPaginaFinal() {
        return paginaFinal;
    }

    public void setPaginaFinal(int paginaFinal) {
        this.paginaFinal = paginaFinal;
    }

    public String getResumo() {
        return resumo;
    }

    public void setResumo(String resumo) {
        this.resumo = resumo;
    }
}