package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import modelo.Editora;

public class TelaEditora extends JFrame {

    private JTextField txtId, txtNome, txtEditorChefe, txtAnoFundacao;
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    public TelaEditora() {
        setTitle("Cadastro de Editoras");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        inicializarComponentes();
        carregarGrid();
    }

    private void inicializarComponentes() {
        JPanel painelCampos = new JPanel(new GridLayout(4, 2, 5, 5));
        txtId = new JTextField(); txtId.setEditable(false);
        txtNome = new JTextField();
        txtEditorChefe = new JTextField();
        txtAnoFundacao = new JTextField();

        painelCampos.add(new JLabel("Código (ID):")); painelCampos.add(txtId);
        painelCampos.add(new JLabel("Nome:")); painelCampos.add(txtNome);
        painelCampos.add(new JLabel("Editor Chefe:")); painelCampos.add(txtEditorChefe);
        painelCampos.add(new JLabel("Ano de Fundação:")); painelCampos.add(txtAnoFundacao);

        JPanel painelBotoes = new JPanel();
        JButton btnSalvar = new JButton("Salvar");
        JButton btnAlterar = new JButton("Alterar");
        JButton btnExcluir = new JButton("Excluir");
        JButton btnLimpar = new JButton("Limpar");

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnAlterar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnLimpar);

        modeloTabela = new DefaultTableModel(new String[]{"ID", "Nome", "Editor Chefe", "Ano"}, 0);
        tabela = new JTable(modeloTabela);
        tabela.setDefaultEditor(Object.class, null);
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) selecionarLinha();
        });

        btnSalvar.addActionListener(e -> acaoSalvar());
        btnAlterar.addActionListener(e -> acaoAlterar());
        btnExcluir.addActionListener(e -> acaoExcluir());
        btnLimpar.addActionListener(e -> limparCampos());

        JPanel topo = new JPanel(new BorderLayout());
        topo.add(painelCampos, BorderLayout.CENTER);
        topo.add(painelBotoes, BorderLayout.SOUTH);

        getContentPane().add(topo, BorderLayout.NORTH);
        getContentPane().add(new JScrollPane(tabela), BorderLayout.CENTER);
    }

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtEditorChefe.setText("");
        txtAnoFundacao.setText("");
        tabela.clearSelection();
    }

    private void acaoSalvar() {
        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome da editora.");
            return;
        }

        try {
            int ano = txtAnoFundacao.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtAnoFundacao.getText().trim());
            Editora ed = new Editora();
            ed.setNome(txtNome.getText().trim());
            ed.setEditorChefe(txtEditorChefe.getText().trim());
            ed.setAnoFundacao(ano);

            ed.salvar();

            JOptionPane.showMessageDialog(this, "Editora salva com sucesso!");
            limparCampos();
            carregarGrid();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ano de fundação deve ser um número.");
        }
    }

    private void acaoAlterar() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione uma editora na tabela.");
            return;
        }

        try {
            int ano = txtAnoFundacao.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtAnoFundacao.getText().trim());
            Editora ed = new Editora();
            ed.setId(Integer.parseInt(txtId.getText()));
            ed.setNome(txtNome.getText().trim());
            ed.setEditorChefe(txtEditorChefe.getText().trim());
            ed.setAnoFundacao(ano);

            ed.alterar();

            JOptionPane.showMessageDialog(this, "Editora alterada com sucesso!");
            limparCampos();
            carregarGrid();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ano de fundação inválido.");
        }
    }

    private void acaoExcluir() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione uma editora para excluir.");
            return;
        }

        Editora ed = new Editora();
        ed.setId(Integer.parseInt(txtId.getText()));

        ed.excluir();

        JOptionPane.showMessageDialog(this, "Editora excluída com sucesso!");
        limparCampos();
        carregarGrid();
    }

    private void carregarGrid() {
        modeloTabela.setRowCount(0);
        for (Editora ed : TelaPrincipal.editoras) {
            modeloTabela.addRow(new Object[]{ed.getId(), ed.getNome(), ed.getEditorChefe(), ed.getAnoFundacao()});
        }
    }

    private void selecionarLinha() {
        int row = tabela.getSelectedRow();
        if (row != -1) {
            int id = (int) modeloTabela.getValueAt(row, 0);
            Editora ed = Editora.pesquisar(id);
            if (ed != null) {
                txtId.setText(String.valueOf(ed.getId()));
                txtNome.setText(ed.getNome());
                txtEditorChefe.setText(ed.getEditorChefe());
                txtAnoFundacao.setText(String.valueOf(ed.getAnoFundacao()));
            }
        }
    }
}