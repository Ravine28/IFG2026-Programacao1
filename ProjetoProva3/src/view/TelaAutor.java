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

public class TelaAutor extends JFrame {

    private JTextField campoId;
    private JTextField campoNome;
    private JTextField campoNomeMae;
    private JTextField campoCidadeNascimento;
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    public TelaAutor() {
        setTitle("Cadastro de Autor");
        setSize(620, 480);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel labelId = new JLabel("Id:");
        labelId.setBounds(20, 20, 140, 25);
        add(labelId);

        campoId = new JTextField();
        campoId.setBounds(165, 20, 80, 25);
        campoId.setEditable(false);
        add(campoId);

        JLabel labelNome = new JLabel("Nome:");
        labelNome.setBounds(20, 55, 140, 25);
        add(labelNome);

        campoNome = new JTextField();
        campoNome.setBounds(165, 55, 415, 25);
        add(campoNome);

        JLabel labelNomeMae = new JLabel("Nome da Mãe:");
        labelNomeMae.setBounds(20, 90, 140, 25);
        add(labelNomeMae);

        campoNomeMae = new JTextField();
        campoNomeMae.setBounds(165, 90, 415, 25);
        add(campoNomeMae);

        JLabel labelCidade = new JLabel("Cidade Nascimento:");
        labelCidade.setBounds(20, 125, 140, 25);
        add(labelCidade);

        campoCidadeNascimento = new JTextField();
        campoCidadeNascimento.setBounds(165, 125, 415, 25);
        add(campoCidadeNascimento);

        JButton botaoSalvar = new JButton("Salvar");
        botaoSalvar.setBounds(20, 165, 100, 30);
        botaoSalvar.addActionListener(e -> salvar());
        add(botaoSalvar);

        JButton botaoAlterar = new JButton("Alterar");
        botaoAlterar.setBounds(130, 165, 100, 30);
        botaoAlterar.addActionListener(e -> alterar());
        add(botaoAlterar);

        JButton botaoExcluir = new JButton("Excluir");
        botaoExcluir.setBounds(240, 165, 100, 30);
        botaoExcluir.addActionListener(e -> excluir());
        add(botaoExcluir);

        JButton botaoPesquisar = new JButton("Pesquisar");
        botaoPesquisar.setBounds(350, 165, 110, 30);
        botaoPesquisar.addActionListener(e -> pesquisar());
        add(botaoPesquisar);

        modeloTabela = new DefaultTableModel();
        modeloTabela.addColumn("Id");
        modeloTabela.addColumn("Nome");
        modeloTabela.addColumn("Nome da Mãe");
        modeloTabela.addColumn("Cidade de Nascimento");

        tabela = new JTable(modeloTabela);
        tabela.setDefaultEditor(Object.class, null);
        tabela.getSelectionModel().addListSelectionListener(e -> selecionar());

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(20, 210, 560, 210);
        add(scroll);

        carregarTabela("");
    }

    private void carregarTabela(String filtro) {
        modeloTabela.setRowCount(0);

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao
                    .prepareStatement("select * from autor where lower(nome) like ? order by id");
            comando.setString(1, "%" + filtro.toLowerCase() + "%");
            ResultSet resultado = comando.executeQuery();

            while (resultado.next()) {
                modeloTabela.addRow(new Object[] {
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("nome_mae"),
                        resultado.getString("cidade_nascimento")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar os autores: " + e.getMessage());
        }
    }

    private void limparCampos() {
        campoId.setText("");
        campoNome.setText("");
        campoNomeMae.setText("");
        campoCidadeNascimento.setText("");
        tabela.clearSelection();
    }

    private void selecionar() {
        int linha = tabela.getSelectedRow();

        if (linha == -1) {
            return;
        }

        campoId.setText(String.valueOf(modeloTabela.getValueAt(linha, 0)));
        campoNome.setText(String.valueOf(modeloTabela.getValueAt(linha, 1)));
        campoNomeMae.setText(modeloTabela.getValueAt(linha, 2) != null ? modeloTabela.getValueAt(linha, 2).toString() : "");
        campoCidadeNascimento.setText(modeloTabela.getValueAt(linha, 3) != null ? modeloTabela.getValueAt(linha, 3).toString() : "");
    }

    private void salvar() {
        String nome = campoNome.getText().trim();
        String nomeMae = campoNomeMae.getText().trim();
        String cidade = campoCidadeNascimento.getText().trim();

        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome do autor.");
            return;
        }

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao
                    .prepareStatement("insert into autor (nome, nome_mae, cidade_nascimento) values (?, ?, ?)");
            comando.setString(1, nome);
            comando.setString(2, nomeMae);
            comando.setString(3, cidade);
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar o autor: " + e.getMessage());
            return;
        }

        limparCampos();
        carregarTabela("");
    }

    private void alterar() {
        if (campoId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um autor na grid.");
            return;
        }

        String nome = campoNome.getText().trim();
        String nomeMae = campoNomeMae.getText().trim();
        String cidade = campoCidadeNascimento.getText().trim();

        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome do autor.");
            return;
        }

        int id = Integer.parseInt(campoId.getText());

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao
                    .prepareStatement("update autor set nome = ?, nome_mae = ?, cidade_nascimento = ? where id = ?");
            comando.setString(1, nome);
            comando.setString(2, nomeMae);
            comando.setString(3, cidade);
            comando.setInt(4, id);
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao alterar o autor: " + e.getMessage());
            return;
        }

        limparCampos();
        carregarTabela("");
    }

    private void excluir() {
        if (campoId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um autor na grid.");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this, "Deseja excluir o autor?", "Excluir",
                JOptionPane.YES_NO_OPTION);

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(campoId.getText());

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao.prepareStatement("delete from autor where id = ?");
            comando.setInt(1, id);
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir o autor: " + e.getMessage());
            return;
        }

        limparCampos();
        carregarTabela("");
    }

    private void pesquisar() {
        carregarTabela(campoNome.getText().trim());
    }
}