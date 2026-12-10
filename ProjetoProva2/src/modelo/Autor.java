package modelo;

import view.TelaPrincipal;

public class Autor {
    private int id;
    private String nome;
    private String nomeMae;
    private String cidadeNascimento;

    public Autor() {}

    public Autor(int id, String nome, String nomeMae, String cidadeNascimento) {
        this.id = id;
        this.nome = nome;
        this.nomeMae = nomeMae;
        this.cidadeNascimento = cidadeNascimento;
    }

    public void salvar() {
        this.id = TelaPrincipal.proximoIdAutor++;
        TelaPrincipal.autores.add(this);
    }

    public void alterar() {
        for (Autor a : TelaPrincipal.autores) {
            if (a.getId() == this.id) {
                a.setNome(this.nome);
                a.setNomeMae(this.nomeMae);
                a.setCidadeNascimento(this.cidadeNascimento);
                break;
            }
        }
    }

    public void excluir() {
        TelaPrincipal.autores.removeIf(a -> a.getId() == this.id);
    }

    public static Autor pesquisar(int id) {
        for (Autor a : TelaPrincipal.autores) {
            if (a.getId() == id) {
                return a;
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

    public String getNomeMae() { 
        return nomeMae; 
    }
    
    public void setNomeMae(String nomeMae) { 
        this.nomeMae = nomeMae; 
    }

    public String getCidadeNascimento() { 
        return cidadeNascimento; 
    }
    
    public void setCidadeNascimento(String cidadeNascimento) { 
        this.cidadeNascimento = cidadeNascimento; 
    }

    @Override
    public String toString() {
        return nome;
    }
}