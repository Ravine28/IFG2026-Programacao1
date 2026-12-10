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

import modelo.Autor;

public class TelaAutor extends JFrame {

    private JTextField txtId, txtNome, txtNomeMae, txtCidadeNascimento;
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    public TelaAutor() {
        setTitle("Cadastro de Autores");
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
        txtNomeMae = new JTextField();
        txtCidadeNascimento = new JTextField();

        painelCampos.add(new JLabel("Código (ID):")); painelCampos.add(txtId);
        painelCampos.add(new JLabel("Nome:")); painelCampos.add(txtNome);
        painelCampos.add(new JLabel("Nome da Mãe:")); painelCampos.add(txtNomeMae);
        painelCampos.add(new JLabel("Cidade de Nascimento:")); painelCampos.add(txtCidadeNascimento);

        JPanel painelBotoes = new JPanel();
        JButton btnSalvar = new JButton("Salvar");
        JButton btnAlterar = new JButton("Alterar");
        JButton btnExcluir = new JButton("Excluir");
        JButton btnLimpar = new JButton("Limpar");

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnAlterar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnLimpar);

        modeloTabela = new DefaultTableModel(new String[]{"ID", "Nome", "Mãe", "Cidade"}, 0);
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
        txtNomeMae.setText("");
        txtCidadeNascimento.setText("");
        tabela.clearSelection();
    }

    private void acaoSalvar() {
        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome do autor.");
            return;
        }

        Autor a = new Autor();
        a.setNome(txtNome.getText().trim());
        a.setNomeMae(txtNomeMae.getText().trim());
        a.setCidadeNascimento(txtCidadeNascimento.getText().trim());

        a.salvar();

        JOptionPane.showMessageDialog(this, "Autor salvo com sucesso!");
        limparCampos();
        carregarGrid();
    }

    private void acaoAlterar() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um autor na tabela.");
            return;
        }

        Autor a = new Autor();
        a.setId(Integer.parseInt(txtId.getText()));
        a.setNome(txtNome.getText().trim());
        a.setNomeMae(txtNomeMae.getText().trim());
        a.setCidadeNascimento(txtCidadeNascimento.getText().trim());

        a.alterar();

        JOptionPane.showMessageDialog(this, "Autor alterado com sucesso!");
        limparCampos();
        carregarGrid();
    }

    private void acaoExcluir() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um autor para excluir.");
            return;
        }

        Autor a = new Autor();
        a.setId(Integer.parseInt(txtId.getText()));

        a.excluir();

        JOptionPane.showMessageDialog(this, "Autor excluído com sucesso!");
        limparCampos();
        carregarGrid();
    }

    private void carregarGrid() {
        modeloTabela.setRowCount(0);
        for (Autor a : TelaPrincipal.autores) {
            modeloTabela.addRow(new Object[]{a.getId(), a.getNome(), a.getNomeMae(), a.getCidadeNascimento()});
        }
    }

    private void selecionarLinha() {
        int row = tabela.getSelectedRow();
        if (row != -1) {
            int id = (int) modeloTabela.getValueAt(row, 0);
            Autor a = Autor.pesquisar(id);
            if (a != null) {
                txtId.setText(String.valueOf(a.getId()));
                txtNome.setText(a.getNome());
                txtNomeMae.setText(a.getNomeMae());
                txtCidadeNascimento.setText(a.getCidadeNascimento());
            }
        }
    }
}