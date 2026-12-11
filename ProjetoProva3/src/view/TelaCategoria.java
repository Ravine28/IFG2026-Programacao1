package view;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import database.Conexao;


public class TelaCategoria extends JFrame {

    private JTextField campoId;
    private JTextField campoNome;
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    public TelaCategoria() {
        setTitle("Cadastro de Categoria");
        setSize(500, 420);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel labelId = new JLabel("Id:");
        labelId.setBounds(20, 20, 60, 25);
        add(labelId);

        campoId = new JTextField();
        campoId.setBounds(80, 20, 80, 25);
        campoId.setEditable(false);
        add(campoId);

        JLabel labelNome = new JLabel("Nome:");
        labelNome.setBounds(20, 55, 60, 25);
        add(labelNome);

        campoNome = new JTextField();
        campoNome.setBounds(80, 55, 380, 25);
        add(campoNome);

        JButton botaoSalvar = new JButton("Salvar");
        botaoSalvar.setBounds(20, 95, 100, 30);
        botaoSalvar.addActionListener(e -> salvar());
        add(botaoSalvar);

        JButton botaoAlterar = new JButton("Alterar");
        botaoAlterar.setBounds(130, 95, 100, 30);
        botaoAlterar.addActionListener(e -> alterar());
        add(botaoAlterar);

        JButton botaoExcluir = new JButton("Excluir");
        botaoExcluir.setBounds(240, 95, 100, 30);
        botaoExcluir.addActionListener(e -> excluir());
        add(botaoExcluir);

        JButton botaoPesquisar = new JButton("Pesquisar");
        botaoPesquisar.setBounds(350, 95, 110, 30);
        botaoPesquisar.addActionListener(e -> pesquisar());
        add(botaoPesquisar);

        modeloTabela = new DefaultTableModel();
        modeloTabela.addColumn("Id");
        modeloTabela.addColumn("Nome");

        tabela = new JTable(modeloTabela);
        tabela.setDefaultEditor(Object.class, null);
        tabela.getSelectionModel().addListSelectionListener(e -> selecionar());

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(20, 140, 440, 220);
        add(scroll);

        carregarTabela("");
    }

    private void carregarTabela(String filtro) {
        modeloTabela.setRowCount(0);

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao
                    .prepareStatement("select * from categoria where lower(nome) like ? order by id");
            comando.setString(1, "%" + filtro.toLowerCase() + "%");
            ResultSet resultado = comando.executeQuery();

            while (resultado.next()) {
                modeloTabela.addRow(new Object[] { resultado.getInt("id"), resultado.getString("nome") });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar as categorias: " + e.getMessage());
        }
    }

    private void limparCampos() {
        campoId.setText("");
        campoNome.setText("");
        tabela.clearSelection();
    }

    private void selecionar() {
        int linha = tabela.getSelectedRow();

        if (linha == -1) {
            return;
        }

        campoId.setText(modeloTabela.getValueAt(linha, 0).toString());
        campoNome.setText(modeloTabela.getValueAt(linha, 1).toString());
    }

    private void salvar() {
        String nome = campoNome.getText().trim();

        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome da categoria.");
            return;
        }

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao.prepareStatement("insert into categoria (nome) values (?)");
            comando.setString(1, nome);
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar a categoria: " + e.getMessage());
            return;
        }

        limparCampos();
        carregarTabela("");
    }

    private void alterar() {
        if (campoId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione uma categoria na grid.");
            return;
        }

        String nome = campoNome.getText().trim();

        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome da categoria.");
            return;
        }

        int id = Integer.parseInt(campoId.getText());

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao.prepareStatement("update categoria set nome = ? where id = ?");
            comando.setString(1, nome);
            comando.setInt(2, id);
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao alterar a categoria: " + e.getMessage());
            return;
        }

        limparCampos();
        carregarTabela("");
    }

    private void excluir() {
        if (campoId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione uma categoria na grid.");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this, "Deseja excluir a categoria?", "Excluir",
                JOptionPane.YES_NO_OPTION);

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(campoId.getText());

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao.prepareStatement("delete from categoria where id = ?");
            comando.setInt(1, id);
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir a categoria: " + e.getMessage());
            return;
        }

        limparCampos();
        carregarTabela("");
    }

    private void pesquisar() {
        carregarTabela(campoNome.getText().trim());
    }
}