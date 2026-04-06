package view;

import crud.Dados;

public class tela1 extends javax.swing.JFrame implements java.awt.event.ActionListener {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(tela1.class.getName());
    private Dados repositorio = new Dados();
  
    public tela1() {
        initComponents();
    }

  
    @SuppressWarnings("unchecked")
                            
    private void initComponents() {

        labelTitulo = new javax.swing.JLabel();
        labelEscolhaFuncao = new javax.swing.JLabel();
        panelBotoes = new javax.swing.JPanel();
        // buttonAdicionar = new javax.swing.JButton();
        // buttonRemover = new javax.swing.JButton();
        // buttonVisualizar = new javax.swing.JButton();
        // buttonModificar = new javax.swing.JButton();
        buttonAdicionar.addActionListener(this);
        buttonRemover.addActionListener(this);
        buttonVisualizar.addActionListener(this);
        buttonModificar.addActionListener(this);


        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setAutoRequestFocus(false);

        labelTitulo.setFont(new java.awt.Font("Yu Gothic UI Light", 1, 36)); // NOI18N
        labelTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelTitulo.setText("Trabalho CRUD - LP2");

        labelEscolhaFuncao.setFont(new java.awt.Font("Yu Gothic UI Light", 0, 18)); // NOI18N
        labelEscolhaFuncao.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelEscolhaFuncao.setText("Escolha uma função abaixo");

        buttonAdicionar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        buttonAdicionar.setText("Adicionar");
        buttonAdicionar.addActionListener(this::buttonAdicionarActionPerformed);

        buttonRemover.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        buttonRemover.setText("Remover");

        buttonVisualizar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        buttonVisualizar.setText("Visualizar");

        buttonModificar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        buttonModificar.setText("Modificar");

        javax.swing.GroupLayout panelBotoesLayout = new javax.swing.GroupLayout(panelBotoes);
        panelBotoes.setLayout(panelBotoesLayout);
        panelBotoesLayout.setHorizontalGroup(
            panelBotoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBotoesLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelBotoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelBotoesLayout.createSequentialGroup()
                        .addComponent(buttonVisualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(46, 46, 46)
                        .addComponent(buttonModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBotoesLayout.createSequentialGroup()
                        .addComponent(buttonAdicionar, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(buttonRemover, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        panelBotoesLayout.setVerticalGroup(
            panelBotoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBotoesLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelBotoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buttonAdicionar, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buttonRemover, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                .addGroup(panelBotoesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buttonVisualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buttonModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(43, Short.MAX_VALUE)
                .addComponent(panelBotoes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 38, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelTitulo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(labelEscolhaFuncao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(labelEscolhaFuncao)
                .addGap(18, 18, 18)
                .addComponent(panelBotoes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>                        

    private void buttonAdicionarActionPerformed(java.awt.event.ActionEvent evt) {                                                
         TelaCadastro telaCadastro = new TelaCadastro(repositorio);
        telaCadastro.setVisible(true);
    } 
    @Override
public void actionPerformed(java.awt.event.ActionEvent e) {
    // Verifica se o clique veio do botão Adicionar
    if (e.getSource() == buttonAdicionar) {
        abrirTelaCadastro();
    } 
    // Você pode adicionar os outros botões depois:
    // else if (e.getSource() == buttonRemover) { ... }
}

// Criamos um método simples para organizar o código
private void abrirTelaCadastro() {
    TelaCadastro telaCad = new TelaCadastro(repositorio);
    telaCad.setVisible(true);
}                                              

    public static void main(String args[]) {
   
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(() -> new tela1().setVisible(true));
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton buttonAdicionar;
    private javax.swing.JButton buttonModificar;
    private javax.swing.JButton buttonRemover;
    private javax.swing.JButton buttonVisualizar;
    private javax.swing.JLabel labelEscolhaFuncao;
    private javax.swing.JLabel labelTitulo;
    private javax.swing.JPanel panelBotoes;
    // End of variables declaration                   
}
