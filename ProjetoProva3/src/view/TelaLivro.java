package view;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;

import database.Conexao;
import model.Autor;
import model.Capitulo;
import model.Categoria;
import model.Editora;
import model.Livro;

public class TelaLivro extends JFrame {

    private JTextField campoId;
    private JTextField campoIssn;
    private JTextField campoAnoPublicacao;
    private JTextField campoNome;
    private JTextField campoResenha;
    private JComboBox<Autor> comboAutor;
    private JComboBox<Editora> comboEditora;
    private JComboBox<Categoria> comboCategoria;

    // Grid principal dos livros
    private JTable tabela;
    private DefaultTableModel modeloTabela;

    // Grid lateral dos capítulos do livro selecionado (composição)
    private JTable tabelaCapitulos;
    private DefaultTableModel modeloCapitulos;
    private Livro livroSelecionado;

    public TelaLivro() {
        setTitle("Cadastro de Livro");
        setSize(1180, 560);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // --- Campos do Livro ---
        JLabel labelId = new JLabel("Id:");
        labelId.setBounds(20, 20, 85, 25);
        add(labelId);

        campoId = new JTextField();
        campoId.setBounds(105, 20, 70, 25);
        campoId.setEditable(false);
        add(campoId);

        JLabel labelIssn = new JLabel("ISSN:");
        labelIssn.setBounds(195, 20, 45, 25);
        add(labelIssn);

        campoIssn = new JTextField();
        campoIssn.setBounds(245, 20, 120, 25);
        add(campoIssn);

        JLabel labelAno = new JLabel("Ano Publ.:");
        labelAno.setBounds(385, 20, 75, 25);
        add(labelAno);

        campoAnoPublicacao = new JTextField();
        campoAnoPublicacao.setBounds(465, 20, 100, 25);
        add(campoAnoPublicacao);

        JLabel labelNome = new JLabel("Nome:");
        labelNome.setBounds(20, 55, 85, 25);
        add(labelNome);

        campoNome = new JTextField();
        campoNome.setBounds(105, 55, 575, 25);
        add(campoNome);

        JLabel labelAutor = new JLabel("Autor:");
        labelAutor.setBounds(20, 90, 85, 25);
        add(labelAutor);

        comboAutor = new JComboBox<>();
        comboAutor.setBounds(105, 90, 235, 25);
        add(comboAutor);

        JLabel labelEditora = new JLabel("Editora:");
        labelEditora.setBounds(360, 90, 75, 25);
        add(labelEditora);

        comboEditora = new JComboBox<>();
        comboEditora.setBounds(440, 90, 240, 25);
        add(comboEditora);

        JLabel labelCategoria = new JLabel("Categoria:");
        labelCategoria.setBounds(20, 125, 85, 25);
        add(labelCategoria);

        comboCategoria = new JComboBox<>();
        comboCategoria.setBounds(105, 125, 235, 25);
        add(comboCategoria);

        JLabel labelResenha = new JLabel("Resenha:");
        labelResenha.setBounds(20, 160, 85, 25);
        add(labelResenha);

        campoResenha = new JTextField();
        campoResenha.setBounds(105, 160, 575, 25);
        add(campoResenha);

        // --- Botões do Livro ---
        JButton botaoSalvar = new JButton("Salvar");
        botaoSalvar.setBounds(20, 200, 95, 30);
        botaoSalvar.addActionListener(e -> salvar());
        add(botaoSalvar);

        JButton botaoAlterar = new JButton("Alterar");
        botaoAlterar.setBounds(125, 200, 95, 30);
        botaoAlterar.addActionListener(e -> alterar());
        add(botaoAlterar);

        JButton botaoExcluir = new JButton("Excluir");
        botaoExcluir.setBounds(230, 200, 95, 30);
        botaoExcluir.addActionListener(e -> excluir());
        add(botaoExcluir);

        JButton botaoPesquisar = new JButton("Pesquisar");
        botaoPesquisar.setBounds(335, 200, 105, 30);
        botaoPesquisar.addActionListener(e -> pesquisar());
        add(botaoPesquisar);

        JButton botaoVisualizarCapitulos = new JButton("Visualizar Capítulos");
        botaoVisualizarCapitulos.setBounds(450, 200, 175, 30);
        botaoVisualizarCapitulos.addActionListener(e -> visualizarCapitulos());
        add(botaoVisualizarCapitulos);

        // --- Grid de Livros ---
        modeloTabela = new DefaultTableModel();
        modeloTabela.addColumn("Id");
        modeloTabela.addColumn("Nome");
        modeloTabela.addColumn("ISSN");
        modeloTabela.addColumn("Ano");
        modeloTabela.addColumn("Autor");
        modeloTabela.addColumn("Editora");
        modeloTabela.addColumn("Categoria");

        tabela = new JTable(modeloTabela);
        tabela.setDefaultEditor(Object.class, null);
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selecionar();
            }
        });

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(20, 245, 660, 255);
        add(scroll);

        // --- Capítulos do Livro (Composição) ---
        JLabel labelCapitulos = new JLabel("Capítulos do livro:");
        labelCapitulos.setBounds(700, 20, 250, 25);
        add(labelCapitulos);

        JButton botaoNovoCapitulo = new JButton("Novo capítulo");
        botaoNovoCapitulo.setBounds(700, 50, 160, 30);
        botaoNovoCapitulo.addActionListener(e -> novoCapitulo());
        add(botaoNovoCapitulo);

        JLabel labelDicaCapitulo = new JLabel("Enter grava, Delete exclui");
        labelDicaCapitulo.setBounds(700, 85, 260, 20);
        add(labelDicaCapitulo);

        modeloCapitulos = new DefaultTableModel();
        modeloCapitulos.addColumn("Nº");
        modeloCapitulos.addColumn("Título");
        modeloCapitulos.addColumn("P. Ini");
        modeloCapitulos.addColumn("P. Fim");
        modeloCapitulos.addColumn("Resumo");

        tabelaCapitulos = new JTable(modeloCapitulos);
        modeloCapitulos.addTableModelListener(e -> {
            if (e.getType() == TableModelEvent.UPDATE) {
                alterarCapitulo(e.getFirstRow());
            }
        });
        tabelaCapitulos.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_DELETE) {
                    excluirCapitulo();
                    e.consume();
                }
            }
        });
        tabelaCapitulos.getColumnModel().getColumn(0).setPreferredWidth(40);
        tabelaCapitulos.getColumnModel().getColumn(1).setPreferredWidth(130);
        tabelaCapitulos.getColumnModel().getColumn(2).setPreferredWidth(50);
        tabelaCapitulos.getColumnModel().getColumn(3).setPreferredWidth(50);
        tabelaCapitulos.getColumnModel().getColumn(4).setPreferredWidth(180);

        JScrollPane scrollCapitulos = new JScrollPane(tabelaCapitulos);
        scrollCapitulos.setBounds(700, 110, 450, 390);
        add(scrollCapitulos);

        carregarCombos();
        limparCampos();
        carregarTabela("");
    }

    private void carregarCombos() {
        try {
            Connection conexao = Conexao.getConnection();

            PreparedStatement comando = conexao.prepareStatement("select * from autor order by nome");
            ResultSet resultado = comando.executeQuery();
            while (resultado.next()) {
                Autor autor = new Autor(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("nome_mae"),
                        resultado.getString("cidade_nascimento"));
                comboAutor.addItem(autor);
            }

            comando = conexao.prepareStatement("select * from editora order by nome");
            resultado = comando.executeQuery();
            while (resultado.next()) {
                Editora editora = new Editora(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getString("editor_chefe"),
                        resultado.getInt("ano_fundacao"));
                comboEditora.addItem(editora);
            }

            comando = conexao.prepareStatement("select * from categoria order by nome");
            resultado = comando.executeQuery();
            while (resultado.next()) {
                Categoria categoria = new Categoria(
                        resultado.getInt("id"),
                        resultado.getString("nome"));
                comboCategoria.addItem(categoria);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar autores, editoras e categorias: " + e.getMessage());
        }
    }

    private void carregarTabela(String filtro) {
        modeloTabela.setRowCount(0);

        String sql = "select l.*, a.nome as nome_autor, e.nome as nome_editora, c.nome as nome_categoria"
                + " from livro l"
                + " join autor a on a.id = l.id_autor"
                + " join editora e on e.id = l.id_editora"
                + " join categoria c on c.id = l.id_categoria"
                + " where lower(l.nome) like ?"
                + " order by l.id";

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setString(1, "%" + filtro.toLowerCase() + "%");
            ResultSet resultado = comando.executeQuery();

            while (resultado.next()) {
                modeloTabela.addRow(new Object[] {
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getInt("issn"),
                        resultado.getInt("ano_publicacao"),
                        resultado.getString("nome_autor"),
                        resultado.getString("nome_editora"),
                        resultado.getString("nome_categoria")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar os livros: " + e.getMessage());
        }
    }

    private void limparCampos() {
        campoId.setText("");
        campoIssn.setText("");
        campoAnoPublicacao.setText("");
        campoNome.setText("");
        campoResenha.setText("");
        comboAutor.setSelectedIndex(-1);
        comboEditora.setSelectedIndex(-1);
        comboCategoria.setSelectedIndex(-1);
        livroSelecionado = null;
        modeloCapitulos.setRowCount(0);
    }

    private void selecionar() {
        int linha = tabela.getSelectedRow();

        if (linha == -1) {
            return;
        }

        int id = Integer.parseInt(modeloTabela.getValueAt(linha, 0).toString());

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao.prepareStatement("select * from livro where id = ?");
            comando.setInt(1, id);
            ResultSet resultado = comando.executeQuery();

            if (resultado.next()) {
                limparCampos();
                campoId.setText(String.valueOf(resultado.getInt("id")));
                campoIssn.setText(String.valueOf(resultado.getInt("issn")));
                campoAnoPublicacao.setText(String.valueOf(resultado.getInt("ano_publicacao")));
                campoNome.setText(resultado.getString("nome"));
                campoResenha.setText(resultado.getString("resenha") != null ? resultado.getString("resenha") : "");

                int idAutor = resultado.getInt("id_autor");
                for (int i = 0; i < comboAutor.getItemCount(); i++) {
                    if (comboAutor.getItemAt(i).getId() == idAutor) {
                        comboAutor.setSelectedIndex(i);
                    }
                }

                int idEditora = resultado.getInt("id_editora");
                for (int i = 0; i < comboEditora.getItemCount(); i++) {
                    if (comboEditora.getItemAt(i).getId() == idEditora) {
                        comboEditora.setSelectedIndex(i);
                    }
                }

                int idCategoria = resultado.getInt("id_categoria");
                for (int i = 0; i < comboCategoria.getItemCount(); i++) {
                    if (comboCategoria.getItemAt(i).getId() == idCategoria) {
                        comboCategoria.setSelectedIndex(i);
                    }
                }

                livroSelecionado = new Livro();
                livroSelecionado.setId(id);
                livroSelecionado.setNome(resultado.getString("nome"));
                carregarCapitulos();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao buscar o livro: " + e.getMessage());
        }
    }

    private boolean validarCampos() {
        if (campoNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome do livro.");
            return false;
        }

        try {
            Integer.parseInt(campoIssn.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Informe o ISSN apenas com números inteiros.");
            return false;
        }

        try {
            Integer.parseInt(campoAnoPublicacao.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Informe o ano de publicação apenas com números inteiros.");
            return false;
        }

        if (comboAutor.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um autor.");
            return false;
        }

        if (comboEditora.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma editora.");
            return false;
        }

        if (comboCategoria.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma categoria.");
            return false;
        }

        return true;
    }

    private void salvar() {
        if (!validarCampos()) {
            return;
        }

        Livro livro = new Livro();
        livro.setIssn(Integer.parseInt(campoIssn.getText().trim()));
        livro.setNome(campoNome.getText().trim());
        livro.setResenha(campoResenha.getText().trim());
        livro.setAnoPublicacao(Integer.parseInt(campoAnoPublicacao.getText().trim()));
        livro.setAutor((Autor) comboAutor.getSelectedItem());
        livro.setEditora((Editora) comboEditora.getSelectedItem());
        livro.setCategoria((Categoria) comboCategoria.getSelectedItem());

        String sql = "insert into livro (issn, nome, resenha, ano_publicacao, id_autor, id_editora, id_categoria)"
                + " values (?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setInt(1, livro.getIssn());
            comando.setString(2, livro.getNome());
            comando.setString(3, livro.getResenha());
            comando.setInt(4, livro.getAnoPublicacao());
            comando.setInt(5, livro.getAutor().getId());
            comando.setInt(6, livro.getEditora().getId());
            comando.setInt(7, livro.getCategoria().getId());
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar o livro: " + e.getMessage());
            return;
        }

        limparCampos();
        carregarTabela("");
    }

    private void alterar() {
        if (campoId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um livro na grid.");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        Livro livro = new Livro();
        livro.setId(Integer.parseInt(campoId.getText()));
        livro.setIssn(Integer.parseInt(campoIssn.getText().trim()));
        livro.setNome(campoNome.getText().trim());
        livro.setResenha(campoResenha.getText().trim());
        livro.setAnoPublicacao(Integer.parseInt(campoAnoPublicacao.getText().trim()));
        livro.setAutor((Autor) comboAutor.getSelectedItem());
        livro.setEditora((Editora) comboEditora.getSelectedItem());
        livro.setCategoria((Categoria) comboCategoria.getSelectedItem());

        String sql = "update livro set issn = ?, nome = ?, resenha = ?, ano_publicacao = ?,"
                + " id_autor = ?, id_editora = ?, id_categoria = ? where id = ?";

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setInt(1, livro.getIssn());
            comando.setString(2, livro.getNome());
            comando.setString(3, livro.getResenha());
            comando.setInt(4, livro.getAnoPublicacao());
            comando.setInt(5, livro.getAutor().getId());
            comando.setInt(6, livro.getEditora().getId());
            comando.setInt(7, livro.getCategoria().getId());
            comando.setInt(8, livro.getId());
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao alterar o livro: " + e.getMessage());
            return;
        }

        limparCampos();
        carregarTabela("");
    }

    private void excluir() {
        if (campoId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um livro na grid.");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this, "Deseja excluir o livro e todos os capítulos dele?",
                "Excluir", JOptionPane.YES_NO_OPTION);

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(campoId.getText());

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao.prepareStatement("delete from livro where id = ?");
            comando.setInt(1, id);
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir o livro: " + e.getMessage());
            return;
        }

        limparCampos();
        carregarTabela("");
    }

    private void pesquisar() {
        carregarTabela(campoNome.getText().trim());
    }

    // ----- Capítulos (Composição) -----

    private void visualizarCapitulos() {
        if (livroSelecionado == null) {
            JOptionPane.showMessageDialog(this, "Selecione um livro na grid para visualizar os capítulos.");
            return;
        }

        new TelaCapitulos(this, livroSelecionado).setVisible(true);
    }

    private void carregarCapitulos() {
        livroSelecionado.getCapitulos().clear();
        modeloCapitulos.setRowCount(0);

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao
                    .prepareStatement("select * from capitulo where id_livro = ? order by numero, id");
            comando.setInt(1, livroSelecionado.getId());
            ResultSet resultado = comando.executeQuery();

            while (resultado.next()) {
                Capitulo capitulo = new Capitulo(
                        resultado.getInt("id"),
                        resultado.getInt("numero"),
                        resultado.getString("titulo"),
                        resultado.getInt("pagina_inicial"),
                        resultado.getInt("pagina_final"),
                        resultado.getString("resumo"));

                livroSelecionado.getCapitulos().add(capitulo);
                modeloCapitulos.addRow(new Object[] {
                        String.valueOf(capitulo.getNumero()),
                        capitulo.getTitulo(),
                        String.valueOf(capitulo.getPaginaInicial()),
                        String.valueOf(capitulo.getPaginaFinal()),
                        capitulo.getResumo() != null ? capitulo.getResumo() : ""
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar os capítulos: " + e.getMessage());
        }
    }

    private void novoCapitulo() {
        if (livroSelecionado == null) {
            JOptionPane.showMessageDialog(this, "Selecione um livro na grid para adicionar um capítulo.");
            return;
        }

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao.prepareStatement(
                    "insert into capitulo (numero, titulo, pagina_inicial, pagina_final, resumo, id_livro)"
                            + " values (0, '', 0, 0, '', ?)");
            comando.setInt(1, livroSelecionado.getId());
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao adicionar o capítulo: " + e.getMessage());
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Capítulo adicionado. Preencha os dados na tabela e tecle Enter para gravar.");
        carregarCapitulos();

        int linha = modeloCapitulos.getRowCount() - 1;
        tabelaCapitulos.changeSelection(linha, 0, false, false);
        if (tabelaCapitulos.editCellAt(linha, 0)) {
            tabelaCapitulos.getEditorComponent().requestFocus();
        }
    }

    private void alterarCapitulo(int linha) {
        if (livroSelecionado == null || linha < 0 || linha >= livroSelecionado.getCapitulos().size()) {
            return;
        }

        Capitulo capitulo = livroSelecionado.getCapitulos().get(linha);

        try {
            capitulo.setNumero(Integer.parseInt(String.valueOf(modeloCapitulos.getValueAt(linha, 0)).trim()));
            capitulo.setPaginaInicial(Integer.parseInt(String.valueOf(modeloCapitulos.getValueAt(linha, 2)).trim()));
            capitulo.setPaginaFinal(Integer.parseInt(String.valueOf(modeloCapitulos.getValueAt(linha, 3)).trim()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Número, página inicial e página final devem conter apenas inteiros.");
            return;
        }

        capitulo.setTitulo(String.valueOf(modeloCapitulos.getValueAt(linha, 1)).trim());
        capitulo.setResumo(String.valueOf(modeloCapitulos.getValueAt(linha, 4)).trim());

        String sql = "update capitulo set numero = ?, titulo = ?, pagina_inicial = ?, pagina_final = ?, resumo = ?"
                + " where id = ?";

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao.prepareStatement(sql);
            comando.setInt(1, capitulo.getNumero());
            comando.setString(2, capitulo.getTitulo());
            comando.setInt(3, capitulo.getPaginaInicial());
            comando.setInt(4, capitulo.getPaginaFinal());
            comando.setString(5, capitulo.getResumo());
            comando.setInt(6, capitulo.getId());
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao alterar o capítulo: " + e.getMessage());
        }
    }

    private void excluirCapitulo() {
        int linha = tabelaCapitulos.getSelectedRow();

        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um capítulo na grid.");
            return;
        }

        Capitulo capitulo = livroSelecionado.getCapitulos().get(linha);

        try {
            Connection conexao = Conexao.getConnection();
            PreparedStatement comando = conexao.prepareStatement("delete from capitulo where id = ?");
            comando.setInt(1, capitulo.getId());
            comando.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao excluir o capítulo: " + e.getMessage());
            return;
        }

        JOptionPane.showMessageDialog(this, "Capítulo excluído.");
        carregarCapitulos();
    }
}