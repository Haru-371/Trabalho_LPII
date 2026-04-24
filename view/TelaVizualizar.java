package view;

import crud.Dados;
import model.Pessoa;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaVizualizar extends JFrame {

    private Dados dadosReferencia;
    private JTable tabela;
    private DefaultTableModel modelo;

    public TelaVizualizar(Dados dados) {
        this.dadosReferencia = dados;
        initComponents();
        preencherTabela(); 
    }

    private void initComponents() {
        setTitle("Visualizar Tabela");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] colunas = {"Matrícula", "Nome", "Email", "Cargo"};
        
        modelo = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Torna a tabela apenas leitura
            }
        };

        tabela = new JTable(modelo);
        
        JScrollPane scroll = new JScrollPane(tabela);
        
        add(scroll, BorderLayout.CENTER);
    }

    public void preencherTabela() {

        modelo.setRowCount(0);
        dadosReferencia.leArquivo();

        for (Pessoa p : dadosReferencia.getListaPessoas()) {
            Object[] linha = {
                p.getMatricula(),
                p.getNome(),
                p.getEmail(),
                p.getCargo()
            };
            modelo.addRow(linha); 
        }
    }
}