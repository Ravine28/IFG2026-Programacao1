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

public class TelaEditora extends JFrame {

    private JTextField campoId;
    private JTextField campoNome;
    private JTextField campoEditorChefe;
    private JTextField campoAnoFundacao;
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    public TelaEditora() {
        setTitle("Cadastro de Editora");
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

        JLabel labelEditorChefe = new JLabel("Editor-chefe:");
        labelEditorChefe.setBounds(20, 90, 140, 25);
        add(labelEditorChefe);

        campoEditorChefe = new JTextField();
        campoEditorChefe.setBounds(165, 90, 415, 25);
        add(campoEditorChefe);

        JLabel labelAno = new JLabel("Ano de Fundação:");
        labelAno.setBounds(20, 125, 140, 25);
        add(labelAno);

        campoAnoFundacao = new JTextField();
        campoAnoFundacao.setBounds(165, 125, 120, 25);
        add(campoAnoFundacao);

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
        modeloTabela.addColumn("Editor-chefe");
        modeloTabela.addColumn("Ano de Fundação");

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
                    .prepareStatement("select * from editora where lower(nome) like ? order by id");
            comando.setString(1, "%" + filtro.toLowerCase() + "%");
            ResultSet resultado = comando.executeQuery();

            while (resultado.next()) {
                modeloTabela.addRow(new Object[] {
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("editor_chefe"),
                        resultado.getInt("ano_fundacao")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar as editoras: " + e.getMessage());
        }
    }

    private void limparCampos() {
        campoId.setText("");
        campoNome.setText("");
        campoEditorChefe.setText("");
        campoAnoFundacao.setText("");
        tabela.clearSelection();
    }

    private void selecionar() {
        int linha = tabela.getSelectedRow();

        if (linha == -1) {
            return;
        }

        campoId.setText(String.valueOf(modeloTabela.getValueAt(linha, 0)));
        campoNome.setText(String.valueOf(modeloTabela.getValueAt(linha, 1)));
        campoEditorChefe.setText(modeloTabela.getValueAt(linha, 2) != null ? modeloTabela.getValueAt(linha, 2).toString() : "");
        campoAnoFundacao.setText(String.valueOf(modeloTabela.getValueAt(linha, 3)));
    }

    private void salvar() {
        String nome = campoNome.getText().trim();
        String editorChefe = campoEditorChefe.getText().trim();

        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome da editora.");
            return;
        }

        int anoFundacao;
        try {
            anoFundacao = Integer.parseInt(campoAnoFundacao.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Informe o ano de fundação apenas com números inteiros.");
            return;
        }

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao
                    .prepareStatement("insert into editora (nome, editor_chefe, ano_fundacao) values (?, ?, ?)");
            comando.setString(1, nome);
            comando.setString(2, editorChefe);
            comando.setInt(3, anoFundacao);
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar a editora: " + e.getMessage());
            return;
        }

        limparCampos();
        carregarTabela("");
    }

    private void alterar() {
        if (campoId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione uma editora na grid.");
            return;
        }

        String nome = campoNome.getText().trim();
        String editorChefe = campoEditorChefe.getText().trim();

        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome da editora.");
            return;
        }

        int anoFundacao;
        try {
            anoFundacao = Integer.parseInt(campoAnoFundacao.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Informe o ano de fundação apenas com números inteiros.");
            return;
        }

        int id = Integer.parseInt(campoId.getText());

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao
                    .prepareStatement("update editora set nome = ?, editor_chefe = ?, ano_fundacao = ? where id = ?");
            comando.setString(1, nome);
            comando.setString(2, editorChefe);
            comando.setInt(3, anoFundacao);
            comando.setInt(4, id);
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao alterar a editora: " + e.getMessage());
            return;
        }

        limparCampos();
        carregarTabela("");
    }

    private void excluir() {
        if (campoId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione uma editora na grid.");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this, "Deseja excluir a editora?", "Excluir",
                JOptionPane.YES_NO_OPTION);

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(campoId.getText());

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao.prepareStatement("delete from editora where id = ?");
            comando.setInt(1, id);
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir a editora: " + e.getMessage());
            return;
        }

        limparCampos();
        carregarTabela("");
    }

    private void pesquisar() {
        carregarTabela(campoNome.getText().trim());
    }
}