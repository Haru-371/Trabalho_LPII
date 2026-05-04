package view;

import java.io.File;
import java.util.Scanner;
import crud.Dados;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaVisualizar extends JFrame {

    private JTable tabela;
    private DefaultTableModel modelo;

    public TelaVisualizar(Dados dados) {
        initComponents();
        preencherTabela(); 
    }

    private void initComponents() {
        setTitle("Visualizar Tabela");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        //declarando os nomes das colunas da tabela
        String[] colunas = {"Matrícula", "Nome", "Email", "Senha", "Cargo", "turma", "setor"};
        
        modelo = new DefaultTableModel(colunas, 0) {
            //Fazendo as células não serem editáveis
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabela = new JTable(modelo);
        
        JScrollPane scroll = new JScrollPane(tabela);
        
        add(scroll, BorderLayout.CENTER);
    }

    public void preencherTabela() {
        //Preenchendo a tabela com os dados do arquivo csv
        modelo.setRowCount(0);
        try {
            File arquivo = new File("pessoal.csv");
            Scanner sc = new Scanner(arquivo);
            //pula o cabeçalho
            if (sc.hasNextLine()){
                sc.nextLine();
            } 

            while (sc.hasNextLine()) {
                String linhaTxt = sc.nextLine();
                String[] dados = linhaTxt.split(";", -1);
                
                String[] linhaTabela = {
                    dados[0], // matricula
                    dados[1], // nome
                    dados[2], // email
                    dados[3], //senha
                    dados[4], // cargo
                    dados[5].isEmpty() ? "-" : dados[5], // turma
                    dados[6].isEmpty() ? "-" : dados[6]  // setor
                };
                modelo.addRow(linhaTabela);
            }
            sc.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar a tabela.");
        }
    }      
}