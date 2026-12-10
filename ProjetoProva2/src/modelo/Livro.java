package modelo;

import view.TelaPrincipal;

public class Livro {
    private int id;
    private int issn;
    private String nome;
    private String resenha;
    private int anoPublicacao;
    private Autor autor;       //associação com Autor
    private Editora editora;   //associação com Editora

    public Livro() {}

    public Livro(int id, int issn, String nome, String resenha, int anoPublicacao, Autor autor, Editora editora) {
        this.id = id;
        this.issn = issn;
        this.nome = nome;
        this.resenha = resenha;
        this.anoPublicacao = anoPublicacao;
        this.autor = autor;
        this.editora = editora;
    }

    public void salvar() {
        this.id = TelaPrincipal.proximoIdLivro++;
        TelaPrincipal.livros.add(this);
    }

    public void alterar() {
        for (Livro l : TelaPrincipal.livros) {
            if (l.getId() == this.id) {
                l.setIssn(this.issn);
                l.setNome(this.nome);
                l.setResenha(this.resenha);
                l.setAnoPublicacao(this.anoPublicacao);
                l.setAutor(this.autor);
                l.setEditora(this.editora);
                break;
            }
        }
    }

    public void excluir() {
        TelaPrincipal.livros.removeIf(l -> l.getId() == this.id);
    }

    public static Livro pesquisar(int id) {
        for (Livro l : TelaPrincipal.livros) {
            if (l.getId() == id) {
                return l;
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

    //Relacionamento - Associação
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
}