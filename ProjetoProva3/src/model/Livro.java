package model;
import java.util.ArrayList;

public class Livro {
    private int id;
    private int issn;
    private String nome;
    private String resenha;
    private int anoPublicacao;

    // Agregação: objetos independentes que chegam de fora
    private Autor autor;
    private Editora editora;
    private Categoria categoria;

    // Composição: capítulos nascem dentro do livro; sem setCapitulos()
    private ArrayList<Capitulo> capitulos = new ArrayList<>();

    public Livro() {
    }

    public Livro(int id, int issn, String nome, String resenha, int anoPublicacao,
            Autor autor, Editora editora, Categoria categoria) {
        this.id = id;
        this.issn = issn;
        this.nome = nome;
        this.resenha = resenha;
        this.anoPublicacao = anoPublicacao;
        this.autor = autor;
        this.editora = editora;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIssn() {
        return issn;
    }

    public void setIssn(int issn) {
        this.issn = issn;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getResenha() {
        return resenha;
    }

    public void setResenha(String resenha) {
        this.resenha = resenha;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public Editora getEditora() {
        return editora;
    }

    public void setEditora(Editora editora) {
        this.editora = editora;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public ArrayList<Capitulo> getCapitulos() {
        return capitulos;
    }
}