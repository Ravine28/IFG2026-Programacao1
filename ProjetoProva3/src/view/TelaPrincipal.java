package view;

import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import database.Conexao;

/**
 * Menu central do sistema. As listas e contadores da Prova 2 foram removidos:
 * a persistência e a geração de IDs agora são responsabilidades do PostgreSQL.
 */
public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {
        setTitle("Sistema de Biblioteca - IFG");
        setSize(570, 210);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel labelTitulo = new JLabel("Escolha um cadastro:");
        labelTitulo.setBounds(40, 25, 270, 25);
        add(labelTitulo);

        JButton botaoAutor = new JButton("Autores");
        botaoAutor.setBounds(40, 65, 115, 40);
        botaoAutor.addActionListener(e -> new TelaAutor().setVisible(true));
        add(botaoAutor);

        JButton botaoEditora = new JButton("Editoras");
        botaoEditora.setBounds(165, 65, 115, 40);
        botaoEditora.addActionListener(e -> new TelaEditora().setVisible(true));
        add(botaoEditora);

        JButton botaoCategoria = new JButton("Categorias");
        botaoCategoria.setBounds(290, 65, 115, 40);
        botaoCategoria.addActionListener(e -> new TelaCategoria().setVisible(true));
        add(botaoCategoria);

        JButton botaoLivro = new JButton("Livros");
        botaoLivro.setBounds(415, 65, 115, 40);
        // No Bloco 3, trocaremos a linha abaixo por: new TelaLivro().setVisible(true);
        //botaoLivro.addActionListener(e -> JOptionPane.showMessageDialog(this, "TelaLivro será conectada no Bloco 3."));
        botaoLivro.addActionListener(e -> new TelaLivro().setVisible(true));
        add(botaoLivro);

        JButton botaoTestarConexao = new JButton("Testar conexão com o banco");
        botaoTestarConexao.setBounds(40, 120, 490, 30);
        botaoTestarConexao.addActionListener(e -> testarConexao());
        add(botaoTestarConexao);
    }

    private void testarConexao() {
        try {
            Conexao.getConnection();
            JOptionPane.showMessageDialog(this, "Conexão com o banco OK!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new TelaPrincipal().setVisible(true);
    }
}