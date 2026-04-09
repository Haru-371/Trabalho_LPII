package crud;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import model.*;

public class Crud {

    private String leArquivotodo() {
        String conteudo = "";
        String linha;
        try {
            FileReader fr = new FileReader("pessoal.csv"); 
            BufferedReader in = new BufferedReader(fr);

            while ((linha = in.readLine()) != null) {
                conteudo += linha + "\n";
            }

            in.close();
        } catch (Exception e) {
            System.out.println("Erro função: leArquivoTodo");
        }
        
        return conteudo;
    }
    private String tirarLinha(String matricula) {
        String arquivo = leArquivotodo();

        String[] linhas = arquivo.split("\n");
        String novoConteudo = "";

        for (String linha : linhas) {

            // Mantém a primeira linha
            if (linha.startsWith("matrícula")) {
                novoConteudo += linha + "\n";
            }

            String[] dados = linha.split(";");

            // Verifica a matrícula (primeira coluna)
            if (!dados[0].equals(matricula)) {
                novoConteudo += linha + "\n";
            }
        }
        return novoConteudo;
    
    }
    private boolean modificaArquivo(String novoConteudo) {
        try {
            FileWriter fw = new FileWriter("pessoal.csv");
            PrintWriter out = new PrintWriter(fw);

            out.print(novoConteudo);
            out.close();

            return true;

        } catch (IOException e) {
            return false;
        }
    }
    private String mudaLinha(String matricula, String novalinha){
        String arquivo = leArquivotodo();

        String[] linhas = arquivo.split("\n");
        String novoConteudo = "";

        for (String linha : linhas) {

            // Mantém a primeira linha
            if (linha.startsWith("matrícula")) {
                novoConteudo += linha + "\n";
            }else{
                String[] dados = linha.split(";");

                // Verifica a matrícula (primeira coluna)
                if(dados[0].equals(matricula)){
                    novoConteudo += novalinha + "\n";
                }else {
                    novoConteudo += linha + "\n";
                }
            }

            
        }
        return novoConteudo;
    }

    public void imprimirArquivo(){
        String arquivo = leArquivotodo();
            System.out.println(arquivo);
        
    }
    public void deletarPessoaArquivo(String matricula){
        String novoarquivo = tirarLinha(matricula);
        modificaArquivo(novoarquivo);

        System.out.println("pessoa retirada");
    }
    public void adicionaPessoaArquivo(Pessoa pessoa){
        String arqantigo = leArquivotodo();
        String linhanova = pessoa.toCSV();

        String novoConteudo = arqantigo + linhanova;

        boolean modificou = modificaArquivo(novoConteudo);

        if(modificou){
            System.out.println("Adicionada");
        }else{
            System.out.println("não adicionada");
        }
    }
    public void modificaPessoaArquivo(Pessoa pessoa, String matricula){
        String arquivoNovo = mudaLinha(matricula, pessoa.toCSV());
        if(modificaArquivo(arquivoNovo)){
            System.out.println("pessoa modificada");
        }else{
            System.out.println("ERRO AO MODIFICAR");
        }
    }
}
