package view;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import modelo.Autor;
import modelo.Editora;
import modelo.Livro;

public class TelaLivro extends JFrame {

    private JTextField txtId, txtIssn, txtNome, txtResenha, txtAnoPublicacao;
    private JComboBox<Autor> cbAutor;       //guarda objetos Autor
    private JComboBox<Editora> cbEditora;   //guarda objetos Editora
    private JTable tabelaLivros;
    private DefaultTableModel modeloTabela;

    public TelaLivro() {
        setTitle("Cadastro de Livros");
        setSize(700, 580);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        criarComponentes();
        carregarCombos();
        carregarGrid();
    }

    private void criarComponentes() {
        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(30, 20, 100, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(140, 20, 80, 25);
        txtId.setEditable(false);
        add(txtId);

        JLabel lblIssn = new JLabel("ISSN:");
        lblIssn.setBounds(30, 55, 100, 25);
        add(lblIssn);

        txtIssn = new JTextField();
        txtIssn.setBounds(140, 55, 200, 25);
        add(txtIssn);

        JLabel lblNome = new JLabel("Nome / Título:");
        lblNome.setBounds(30, 90, 100, 25);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(140, 90, 500, 25);
        add(txtNome);

        JLabel lblResenha = new JLabel("Resenha:");
        lblResenha.setBounds(30, 125, 100, 25);
        add(lblResenha);

        txtResenha = new JTextField();
        txtResenha.setBounds(140, 125, 500, 25);
        add(txtResenha);

        JLabel lblAno = new JLabel("Ano Publicação:");
        lblAno.setBounds(30, 160, 100, 25);
        add(lblAno);

        txtAnoPublicacao = new JTextField();
        txtAnoPublicacao.setBounds(140, 160, 100, 25);
        add(txtAnoPublicacao);

        JLabel lblAutor = new JLabel("Autor:");
        lblAutor.setBounds(30, 195, 100, 25);
        add(lblAutor);

        cbAutor = new JComboBox<>();
        cbAutor.setBounds(140, 195, 250, 25);
        add(cbAutor);

        JLabel lblEditora = new JLabel("Editora:");
        lblEditora.setBounds(30, 230, 100, 25);
        add(lblEditora);

        cbEditora = new JComboBox<>();
        cbEditora.setBounds(140, 230, 250, 25);
        add(cbEditora);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(140, 270, 90, 30);
        btnSalvar.addActionListener(e -> acaoSalvar());
        add(btnSalvar);

        JButton btnAlterar = new JButton("Alterar");
        btnAlterar.setBounds(240, 270, 90, 30);
        btnAlterar.addActionListener(e -> acaoAlterar());
        add(btnAlterar);

        JButton btnExcluir = new JButton("Excluir");
        btnExcluir.setBounds(340, 270, 90, 30);
        btnExcluir.addActionListener(e -> acaoExcluir());
        add(btnExcluir);

        JButton btnLimpar = new JButton("Limpar");
        btnLimpar.setBounds(440, 270, 90, 30);
        btnLimpar.addActionListener(e -> limparCampos());
        add(btnLimpar);

        modeloTabela = new DefaultTableModel(new String[]{"ID", "ISSN", "Nome", "Ano", "Autor", "Editora"}, 0);
        tabelaLivros = new JTable(modeloTabela);
        tabelaLivros.setDefaultEditor(Object.class, null);
        tabelaLivros.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) selecionarLinhaGrid();
        });

        JScrollPane scroll = new JScrollPane(tabelaLivros);
        scroll.setBounds(30, 320, 620, 200);
        add(scroll);
    }

    private void carregarCombos() {
        cbAutor.removeAllItems();
        for (Autor a : TelaPrincipal.autores) cbAutor.addItem(a);

        cbEditora.removeAllItems();
        for (Editora ed : TelaPrincipal.editoras) cbEditora.addItem(ed);

        limparCampos();
    }

    private void limparCampos() {
        txtId.setText("");
        txtIssn.setText("");
        txtNome.setText("");
        txtResenha.setText("");
        txtAnoPublicacao.setText("");
        cbAutor.setSelectedIndex(-1);
        cbEditora.setSelectedIndex(-1);
        tabelaLivros.clearSelection();
    }

    private boolean validarCampos() {
        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha o nome do livro.");
            return false;
        }
        if (cbAutor.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um Autor.");
            return false;
        }
        if (cbEditora.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma Editora.");
            return false;
        }
        return true;
    }

    private void acaoSalvar() {
        if (!validarCampos()) return;

        try {
            Livro l = new Livro();
            l.setIssn(Integer.parseInt(txtIssn.getText().trim()));
            l.setNome(txtNome.getText().trim());
            l.setResenha(txtResenha.getText().trim());
            l.setAnoPublicacao(Integer.parseInt(txtAnoPublicacao.getText().trim()));
            l.setAutor((Autor) cbAutor.getSelectedItem());
            l.setEditora((Editora) cbEditora.getSelectedItem());

            l.salvar();

            JOptionPane.showMessageDialog(this, "Livro cadastrado com sucesso!");
            limparCampos();
            carregarGrid();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ISSN e Ano de Publicação devem ser números inteiros.");
        }
    }

    private void acaoAlterar() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um livro na tabela.");
            return;
        }
        if (!validarCampos()) return;

        try {
            Livro l = new Livro();
            l.setId(Integer.parseInt(txtId.getText()));
            l.setIssn(Integer.parseInt(txtIssn.getText().trim()));
            l.setNome(txtNome.getText().trim());
            l.setResenha(txtResenha.getText().trim());
            l.setAnoPublicacao(Integer.parseInt(txtAnoPublicacao.getText().trim()));
            l.setAutor((Autor) cbAutor.getSelectedItem());
            l.setEditora((Editora) cbEditora.getSelectedItem());

            l.alterar();

            JOptionPane.showMessageDialog(this, "Livro alterado com sucesso!");
            limparCampos();
            carregarGrid();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ISSN e Ano devem ser válidos.");
        }
    }

    private void acaoExcluir() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um livro para excluir.");
            return;
        }

        Livro l = new Livro();
        l.setId(Integer.parseInt(txtId.getText()));

        l.excluir();

        JOptionPane.showMessageDialog(this, "Livro excluído com sucesso!");
        limparCampos();
        carregarGrid();
    }

    private void carregarGrid() {
        modeloTabela.setRowCount(0);
        for (Livro l : TelaPrincipal.livros) {
            modeloTabela.addRow(new Object[]{
                l.getId(),
                l.getIssn(),
                l.getNome(),
                l.getAnoPublicacao(),
                l.getAutor() != null ? l.getAutor().getNome() : "",
                l.getEditora() != null ? l.getEditora().getNome() : ""
            });
        }
    }

    private void selecionarLinhaGrid() {
        int linha = tabelaLivros.getSelectedRow();
        if (linha == -1) return;

        int id = (int) modeloTabela.getValueAt(linha, 0);

        Livro l = Livro.pesquisar(id);

        if (l != null) {
            txtId.setText(String.valueOf(l.getId()));
            txtIssn.setText(String.valueOf(l.getIssn()));
            txtNome.setText(l.getNome());
            txtResenha.setText(l.getResenha());
            txtAnoPublicacao.setText(String.valueOf(l.getAnoPublicacao()));
            cbAutor.setSelectedItem(l.getAutor());
            cbEditora.setSelectedItem(l.getEditora());
        }
    }
}