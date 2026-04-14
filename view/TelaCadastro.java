package view;

import crud.Dados;
import model.*;
import javax.swing.*;
import java.awt.*;

public class TelaCadastro extends JFrame implements java.awt.event.ActionListener {
    private JTextField txtMatricula, txtNome, txtEmail, txtSenha, txtTurma, txtSetor;
    private JComboBox<String> comboCargo;
    private javax.swing.JButton btnSalvar;
    private Dados dadosReferencia; // Para salvar os dados na lista principal

    public TelaCadastro(Dados dados) {
        this.dadosReferencia = dados;
        initComponents();
    }
    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        if (e.getSource() == btnSalvar) {
            salvarAcao();
        }
    }

    private void initComponents() {
        setTitle("Cadastro de Pessoa");
        setSize(400, 450);
        setLayout(new GridLayout(8, 2, 10, 10));
        btnSalvar = new javax.swing.JButton("Salvar Cadastro");
        btnSalvar.addActionListener(this);
        // Criando componentes
        add(new JLabel("Matrícula:"));
        txtMatricula = new JTextField();
        add(txtMatricula);

        add(new JLabel("Nome:"));
        txtNome = new JTextField();
        add(txtNome);

        add(new JLabel("Email:"));
        txtEmail = new JTextField();
        add(txtEmail);

        add(new JLabel("Senha:"));
        txtSenha = new JPasswordField();
        add(txtSenha);

        add(new JLabel("Cargo:"));
        comboCargo = new JComboBox<>(new String[]{"Discente", "Geral", "Docente"});
        add(comboCargo);
        
        add(new JLabel("Turma (Só Aluno):"));
        txtTurma = new JTextField();
        add(txtTurma);

        add(new JLabel("Setor (Só Func.):"));
        txtSetor = new JTextField();
        add(txtSetor);

        this.add(btnSalvar);
        

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void salvarAcao() {
        if(txtMatricula.getText().isEmpty()||
        txtNome.getText().isEmpty()||
        txtEmail.getText().isEmpty()||
        txtSenha.getText().isEmpty()){
            JOptionPane.showMessageDialog(this, 
            "Este campo é obrigatório!", 
            "Campo vazio", 
            JOptionPane.WARNING_MESSAGE);
            return;
        }
        String matricula = txtMatricula.getText();
        if(dadosReferencia.matriculaExiste(matricula)){
            JOptionPane.showMessageDialog(this, 
            "Essa matrícula já foi cadastrada!", 
            "Erro de Validação", 
            JOptionPane.WARNING_MESSAGE);
            return;
        }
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
        
        Pessoa novaPessoa;
        if (cargo.equals("Discente")) {
            novaPessoa = new Aluno(matricula, nome, email, senha, cargo, txtTurma.getText());
            if(txtTurma.getText().isEmpty()){
                JOptionPane.showMessageDialog(this, 
                "O campo de turma é obrigatório!", 
                "Campo vazio", 
                JOptionPane.WARNING_MESSAGE);
                return;
            }
        } else if (cargo.equals("Geral")) {
            novaPessoa = new Funcionario(matricula, nome, email, senha, cargo, txtSetor.getText());
            if(txtSetor.getText().isEmpty()){
                JOptionPane.showMessageDialog(this, 
                "O campo de setor é obrigatório!", 
                "Campo vazio", 
                JOptionPane.WARNING_MESSAGE);
                return;
            }
        } else {
            novaPessoa = new Docente(matricula, nome, email, senha, cargo);
        }

        
        dadosReferencia.adicionaPessoaArray(novaPessoa);

        
        JOptionPane.showMessageDialog(this, "Cadastrado com sucesso!",
         "Usuário Cadastrado", JOptionPane.INFORMATION_MESSAGE
        );
        this.dispose(); 
    }
}
