package view;

import crud.Dados;
import java.awt.*;
import javax.swing.*;

public class TelaDeletar extends JFrame implements java.awt.event.ActionListener {
    private JTextField txtMatricula;
    private javax.swing.JButton btnDeletar;
    private Dados dadosReferencia; // Para acessar os dados na lista principal

    public TelaDeletar(Dados dados) {
        this.dadosReferencia = dados;
        initComponents();
    }
    
    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        if (e.getSource() == btnDeletar) {
            deletarAcao(); // Chama aquele método que deleta o Aluno/Docente
        }
    }

    private void initComponents() {
        setTitle("Deletar Pessoa");
        setSize(300, 150);
        setLayout(new GridLayout(2, 2, 10, 10));
        setLocationRelativeTo(null);
        btnDeletar = new javax.swing.JButton("Deletar Pessoa");
        btnDeletar.addActionListener(this);
        // Criando componentes
        add(new JLabel("Matrícula:"));
        txtMatricula = new JTextField();
        add(txtMatricula);

        this.add(btnDeletar);
    }

    private void deletarAcao() {
        String matricula = txtMatricula.getText();
        if (dadosReferencia.buscarPorMatricula(matricula) == null) {
            JOptionPane.showMessageDialog(this, 
            "Matrícula não encontrada! \n Verifique a matrícula e tente novamente.", 
            "Erro de Validação", 
            JOptionPane.WARNING_MESSAGE);
            return;
        }
        dadosReferencia.removerPessoa(matricula); // Deleta do arquivo
        JOptionPane.showMessageDialog(this, 
            "Pessoa removida!", 
            "remoção feita com sucesso", 
            JOptionPane.INFORMATION_MESSAGE);
                this.dispose(); // Fecha a janela após a remoção
    }
}