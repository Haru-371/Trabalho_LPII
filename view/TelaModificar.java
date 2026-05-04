package view;

import crud.Dados;
import java.awt.*;
import javax.swing.*;
import model.*;

public class TelaModificar extends JFrame implements java.awt.event.ActionListener {

    private JTextField txtMatriculaBusca, txtMatriculaEdicao, txtNome, txtEmail, txtSenha, txtTurma, txtSetor;
    private JComboBox<String> comboCargo;
    private JButton btnBuscar, btnSalvar;
    private JLabel lbTurma, lbSetor;

    private Dados dadosReferencia;
    private Pessoa pessoaAtual;

    public TelaModificar(Dados dados) {
        this.dadosReferencia = dados;
        initComponents();
    }

    private void initComponents() {
        setTitle("Modificar Pessoa");
        setSize(400, 450);
        setLayout(new GridLayout(0, 2, 10, 10));

        // Matrícula (busca)
        add(new JLabel("Matrícula:"));
        txtMatriculaBusca = new JTextField();
        add(txtMatriculaBusca);

        btnBuscar = new JButton("Buscar");
        add(btnBuscar);
        btnBuscar.addActionListener(this);
        add(new JLabel(""));




        // Matrícula (edição)
        add(new JLabel("Matrícula:"));
        txtMatriculaEdicao = new JTextField();
        txtMatriculaEdicao.setEnabled(false);
        add(txtMatriculaEdicao);


        // Nome
        add(new JLabel("Nome:"));
        txtNome = new JTextField();
        txtNome.setEnabled(false);
        add(txtNome);

        // Email
        add(new JLabel("Email:"));
        txtEmail = new JTextField();
        txtEmail.setEnabled(false);
        add(txtEmail);

        // Senha
        add(new JLabel("Senha:"));
        txtSenha = new JPasswordField();
        txtSenha.setEnabled(false);
        add(txtSenha);


        // Cargo
        add(new JLabel("Cargo:"));
        comboCargo = new JComboBox<>(new String[]{"Discente", "Geral", "Docente"});
        comboCargo.setEnabled(false);
        comboCargo.addActionListener(this);
        add(comboCargo);

        // Turma
        lbTurma = new JLabel("Turma:");
        add(lbTurma);
        txtTurma = new JTextField();
        add(txtTurma);

        // Setor
        lbSetor = new JLabel("Setor:");
        add(lbSetor);
        txtSetor = new JTextField();
        add(txtSetor);

        // Botão salvar
        btnSalvar = new JButton("Salvar Alterações");
        btnSalvar.addActionListener(this);
        btnSalvar.setEnabled(false);
        add(btnSalvar);

        // esconder inicialmente
        lbTurma.setVisible(false);
        txtTurma.setVisible(false);
        lbSetor.setVisible(false);
        txtSetor.setVisible(false);

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        if (e.getSource() == btnBuscar) {
            buscarPessoa();
        }
        if (e.getSource() == btnSalvar) {
            salvarAlteracoes();
        }
        if (e.getSource() == comboCargo) {
            atualizarCamposVisiveis();
        }
    }

    //Busca os dados da pessoa e preenche os campos para edição
    private void buscarPessoa() {
        String matricula = txtMatriculaBusca.getText();

        pessoaAtual = dadosReferencia.buscarPorMatricula(matricula);

        if (pessoaAtual != null) {
            txtNome.setText(pessoaAtual.getNome());
            txtEmail.setText(pessoaAtual.getEmail());
            txtSenha.setText(pessoaAtual.getSenha());
            txtMatriculaEdicao.setText(pessoaAtual.getMatricula());
            comboCargo.setSelectedItem(pessoaAtual.getCargo());

            // habilitar edição
            txtNome.setEnabled(true);
            txtEmail.setEnabled(true);
            txtSenha.setEnabled(true);
            comboCargo.setEnabled(true);
            btnSalvar.setEnabled(true);
            txtMatriculaEdicao.setEnabled(true);

            // mostrar campos corretos
            atualizarCamposVisiveis();

            // preencher específicos
            if (pessoaAtual instanceof Aluno) {
                txtTurma.setText(((Aluno) pessoaAtual).getTurma());
            } else if (pessoaAtual instanceof Funcionario) {
                txtSetor.setText(((Funcionario) pessoaAtual).getSetor());
            }

        } else {
            JOptionPane.showMessageDialog(this,
                    "Pessoa não encontrada!",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    //Mostra os campos
    private void atualizarCamposVisiveis() {
        String cargo = (String) comboCargo.getSelectedItem();

        lbTurma.setVisible(false);
        txtTurma.setVisible(false);
        lbSetor.setVisible(false);
        txtSetor.setVisible(false);

        if (cargo.equals("Discente")) {
            lbTurma.setVisible(true);
            txtTurma.setVisible(true);
        } else if (cargo.equals("Geral")) {
            lbSetor.setVisible(true);
            txtSetor.setVisible(true);
        }
    }


    private void salvarAlteracoes() {

            String nome = txtNome.getText();
            String email = txtEmail.getText();
            if(!email.contains("@")){
                JOptionPane.showMessageDialog(this, 
                "E-mail inválido! O email deve conter @.", 
                "Erro de Validação", 
                JOptionPane.WARNING_MESSAGE);
            return;
             }
            String senha = txtSenha.getText();
            String cargo = (String) comboCargo.getSelectedItem();


            String matriculaOriginal = pessoaAtual.getMatricula();
            String novaMatricula = txtMatriculaEdicao.getText();
            if(!matriculaOriginal.equals(novaMatricula) && dadosReferencia.matriculaExiste(novaMatricula)){
                JOptionPane.showMessageDialog(this, 
                "Já existe alguém com essa matricula!", 
                "Erro de Validação", 
                JOptionPane.WARNING_MESSAGE);
                return;
            }

            Pessoa novaPessoa;

            if (cargo.equals("Discente")) {
                novaPessoa = new Aluno(novaMatricula, nome, email, senha, cargo, txtTurma.getText());

            } else if (cargo.equals("Geral")) {
                novaPessoa = new Funcionario(novaMatricula, nome, email, senha, cargo, txtSetor.getText());

            } else {
                novaPessoa = new Docente(novaMatricula, nome, email, senha, cargo);
            }

            dadosReferencia.atualizarPessoa(matriculaOriginal, novaPessoa);



            JOptionPane.showMessageDialog(this,
                    "Alterações salvas com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);

            this.dispose();
    }

    
}