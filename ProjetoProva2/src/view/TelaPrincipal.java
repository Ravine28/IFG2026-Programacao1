package view;

import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

import modelo.Autor;
import modelo.Editora;
import modelo.Livro;

public class TelaPrincipal extends JFrame {

    //as listas do item 3.a deixei tudo aqui e não isoladas     em cada classe. 
    public static ArrayList<Autor> autores = new ArrayList<>();
    public static ArrayList<Editora> editoras = new ArrayList<>();
    public static ArrayList<Livro> livros = new ArrayList<>();

    //incremento para os IDs
    public static int proximoIdAutor = 1;
    public static int proximoIdEditora = 1;
    public static int proximoIdLivro = 1;

    public TelaPrincipal() {
        setTitle("Sistema de Biblioteca - IFG");
        setSize(320, 270);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel labelTitulo = new JLabel("Escolha um cadastro:");
        labelTitulo.setBounds(40, 20, 220, 25);
        add(labelTitulo);

        JButton botaoAutor = new JButton("Autores");
        botaoAutor.setBounds(40, 55, 220, 35);
        botaoAutor.addActionListener(e -> new TelaAutor().setVisible(true));
        add(botaoAutor);

        JButton botaoEditora = new JButton("Editoras");
        botaoEditora.setBounds(40, 100, 220, 35);
        botaoEditora.addActionListener(e -> new TelaEditora().setVisible(true));
        add(botaoEditora);

        JButton botaoLivro = new JButton("Livros");
        botaoLivro.setBounds(40, 145, 220, 35);
        botaoLivro.addActionListener(e -> new TelaLivro().setVisible(true));
        add(botaoLivro);

        carregarDadosIniciais();
    }

    private void carregarDadosIniciais() {
        if (autores.isEmpty()) {
            new Autor(0, "Machado de Assis", "Maria Leopoldina", "Rio de Janeiro").salvar();
            new Autor(0, "Clarice Lispector", "Mania Krimgold", "Tchechelnyk").salvar();
        }
        if (editoras.isEmpty()) {
            new Editora(0, "Companhia das Letras", "Luiz Schwarcz", 1986).salvar();
            new Editora(0, "Rocco", "Paulo Rocco", 1975).salvar();
        }
    }

    public static void main(String[] args) {
        new TelaPrincipal().setVisible(true);
    }
}