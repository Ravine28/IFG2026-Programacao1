package view;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import database.Conexao;
import model.Capitulo;
import model.Livro;

/**
 * Popup modal de visualização da composição: recebe o Livro dono e busca no
 * PostgreSQL apenas os capítulos vinculados ao seu id_livro.
 */
public class TelaCapitulos extends JDialog {

    private DefaultTableModel modeloTabela;

    public TelaCapitulos(JFrame dono, Livro livro) {
        super(dono, "Capítulos do livro", true);
        setSize(620, 340);
        setLayout(null);
        setLocationRelativeTo(dono);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JLabel labelTitulo = new JLabel("Capítulos de: " + livro.getNome());
        labelTitulo.setBounds(20, 15, 580, 25);
        add(labelTitulo);

        modeloTabela = new DefaultTableModel();
        modeloTabela.addColumn("Nº");
        modeloTabela.addColumn("Título");
        modeloTabela.addColumn("Pág. Inicial");
        modeloTabela.addColumn("Pág. Final");
        modeloTabela.addColumn("Resumo");

        JTable tabela = new JTable(modeloTabela);
        tabela.setDefaultEditor(Object.class, null);
        tabela.getColumnModel().getColumn(0).setPreferredWidth(45);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(150);
        tabela.getColumnModel().getColumn(2).setPreferredWidth(75);
        tabela.getColumnModel().getColumn(3).setPreferredWidth(75);
        tabela.getColumnModel().getColumn(4).setPreferredWidth(235);

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(20, 50, 580, 195);
        add(scroll);

        JButton botaoFechar = new JButton("Fechar");
        botaoFechar.setBounds(500, 255, 100, 30);
        botaoFechar.addActionListener(e -> dispose());
        add(botaoFechar);

        carregarTabela(livro);
    }

    private void carregarTabela(Livro livro) {
        modeloTabela.setRowCount(0);

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao
                    .prepareStatement("select * from capitulo where id_livro = ? order by numero, id");
            comando.setInt(1, livro.getId());
            ResultSet resultado = comando.executeQuery();

            while (resultado.next()) {
                Capitulo capitulo = new Capitulo(
                        resultado.getInt("id"),
                        resultado.getInt("numero"),
                        resultado.getString("titulo"),
                        resultado.getInt("pagina_inicial"),
                        resultado.getInt("pagina_final"),
                        resultado.getString("resumo"));

                modeloTabela.addRow(new Object[] {
                        capitulo.getNumero(),
                        capitulo.getTitulo(),
                        capitulo.getPaginaInicial(),
                        capitulo.getPaginaFinal(),
                        capitulo.getResumo()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar os capítulos: " + e.getMessage());
        }
    }
}