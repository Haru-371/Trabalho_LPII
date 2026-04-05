package crud;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import model.*;

public class Crud {

    private String leArquivotodo() throws IOException {
        FileReader fr = new FileReader("pessoal.csv"); 
        BufferedReader in = new BufferedReader(fr);

        String conteudo = "";
        String linha;

        while ((linha = in.readLine()) != null) {
            conteudo += linha + "\n";
        }

        in.close();
        return conteudo;
    }
    private String tirarLinha(String matricula) throws IOException {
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
    

    public void imprimirArquivo() throws IOException{
        String arquivo = leArquivotodo();
            System.out.println(arquivo);
        
    }
    public void deletarPessoaArquivo(String matricula) throws IOException{
        String novoarquivo = tirarLinha(matricula);
        modificaArquivo(novoarquivo);

        System.out.println("pessoa retirada");
    }
    public void adicionaPessoaArquivo(Pessoa pessoa) throws IOException {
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

}
