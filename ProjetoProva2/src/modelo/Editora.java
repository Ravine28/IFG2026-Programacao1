package modelo;

import view.TelaPrincipal;

public class Editora {
    private int id;
    private String nome;
    private String editorChefe;
    private int anoFundacao;

    public Editora() {}

    public Editora(int id, String nome, String editorChefe, int anoFundacao) {
        this.id = id;
        this.nome = nome;
        this.editorChefe = editorChefe;
        this.anoFundacao = anoFundacao;
    }

    public void salvar() {
        this.id = TelaPrincipal.proximoIdEditora++;
        TelaPrincipal.editoras.add(this);
    }

    public void alterar() {
        for (Editora e : TelaPrincipal.editoras) {
            if (e.getId() == this.id) {
                e.setNome(this.nome);
                e.setEditorChefe(this.editorChefe);
                e.setAnoFundacao(this.anoFundacao);
                break;
            }
        }
    }

    public void excluir() {
        TelaPrincipal.editoras.removeIf(e -> e.getId() == this.id);
    }

    public static Editora pesquisar(int id) {
        for (Editora e : TelaPrincipal.editoras) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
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