package view;

import crud.Dados;
import java.awt.*;
import javax.swing.*;

public class TelaInicial extends JFrame implements java.awt.event.ActionListener {

    private javax.swing.JButton buttonAdicionar, buttonModificar, buttonRemover, buttonVisualizar;
    private javax.swing.JLabel labelEscolhaFuncao, labelTitulo;
    private javax.swing.JPanel painelTopo, painelBaixo, painelPrincipal;
    
    private Dados repositorio;
  
    public TelaInicial( Dados repositorio) {
        initComponents();
        this.repositorio = repositorio;
    }
                            
    private void initComponents() {
        setTitle("Tela inicial");
        setSize(500, 450);

        labelTitulo = new javax.swing.JLabel();
        labelEscolhaFuncao = new javax.swing.JLabel();
        buttonAdicionar = new javax.swing.JButton();
        buttonRemover = new javax.swing.JButton();
        buttonVisualizar = new javax.swing.JButton();
        buttonModificar = new javax.swing.JButton();
        painelTopo = new JPanel(new GridLayout(2, 1));
        painelBaixo = new JPanel(new GridLayout(2, 2, 10, 10));
        painelPrincipal = new JPanel(new BorderLayout());

        labelTitulo.setFont(new java.awt.Font("Yu Gothic UI Light", 1, 36)); // NOI18N
        labelTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelTitulo.setText("Trabalho CRUD - LP2");
        painelTopo.add(labelTitulo);

        labelEscolhaFuncao.setFont(new java.awt.Font("Yu Gothic UI Light", 0, 18)); // NOI18N
        labelEscolhaFuncao.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelEscolhaFuncao.setText("Escolha uma função abaixo");
        painelTopo.add(labelEscolhaFuncao);

        buttonAdicionar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        buttonAdicionar.setText("Adicionar");
        buttonAdicionar.addActionListener(this);
        painelBaixo.add(buttonAdicionar);

        buttonRemover.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        buttonRemover.setText("Remover");
        buttonRemover.addActionListener(this);
        painelBaixo.add(buttonRemover);

        buttonVisualizar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        buttonVisualizar.setText("Visualizar");
        buttonVisualizar.addActionListener(this);
        painelBaixo.add(buttonVisualizar);

        buttonModificar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        buttonModificar.setText("Modificar");
        buttonModificar.addActionListener(this);
        painelBaixo.add(buttonModificar);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        painelPrincipal.add(painelTopo, BorderLayout.NORTH);
        painelPrincipal.add(painelBaixo, BorderLayout.CENTER);
        add(painelPrincipal);

    }                    



    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        // Verifica se o clique veio do botão Adicionar
        if (e.getSource() == buttonAdicionar) {
            abrirTelaCadastro();
        } 
        if (e.getSource() == buttonRemover) {
            abrirTelaRemocao();
        }
        if (e.getSource() == buttonVisualizar) {
            abrirTelaVisualizacao();
        }
        if (e.getSource() == buttonModificar) {
            abrirTelaModificacao();
        }
    }


    private void abrirTelaCadastro() {
        TelaCadastro telaCad = new TelaCadastro(repositorio);
        telaCad.setVisible(true);
    }            

    private void abrirTelaRemocao() {
        TelaDeletar telaDel = new TelaDeletar(repositorio);
        telaDel.setVisible(true);
    }  
    
    private void abrirTelaVisualizacao(){
        TelaVizualizar telaView = new TelaVizualizar(repositorio);
        telaView.setVisible(true);
    }

    private void abrirTelaModificacao(){
        TelaModificar telaMod = new TelaModificar(repositorio);
        telaMod.setVisible(true);
    }                       
            
}
