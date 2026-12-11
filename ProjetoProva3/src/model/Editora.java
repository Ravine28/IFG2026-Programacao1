package model;
public class Editora {
    private int id;
    private String nome;
    private String editorChefe;
    private int anoFundacao;

    public Editora() {
    }

    public Editora(int id, String nome, String editorChefe, int anoFundacao) {
        this.id = id;
        this.nome = nome;
        this.editorChefe = editorChefe;
        this.anoFundacao = anoFundacao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEditorChefe() {
        return editorChefe;
    }

    public void setEditorChefe(String editorChefe) {
        this.editorChefe = editorChefe;
    }

    public int getAnoFundacao() {
        return anoFundacao;
    }

    public void setAnoFundacao(int anoFundacao) {
        this.anoFundacao = anoFundacao;
    }

    @Override
    public String toString() {
        return nome;
    }
}