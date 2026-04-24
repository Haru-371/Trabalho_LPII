package crud;
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import model.*;

public class Dados {
    //Atributos
    private Pessoa[] pessoas;
    private int contador;
    private Crud crud;

    public boolean matriculaExiste(String matricula){
        for (int i = 0; i < contador; i++) {
            if (pessoas[i].getMatricula().equals(matricula)) {
                return true;
            }
        }
        return false;
    }


    public Dados() {
        pessoas = new Pessoa[400];
        contador = 0;
        crud = new Crud();
    }
    public void leArquivo(){
        this.contador=0;
        try {
            File arquivo = new File("pessoal.csv");
            Scanner sc = new Scanner(arquivo);
            sc.nextLine(); // ignora a primeira linha (cabeçalho)
            while (sc.hasNextLine()) {
                String linha = sc.nextLine();
                String[] dados = linha.split(";", -1);
                String matricula = dados[0];
                String nome = dados[1];
                String email = dados[2];
                String senha = dados[3];
                String cargo = dados[4];
                String turma = dados[5];
                String setor = dados[6];
                if (cargo.equals("Discente")) {
                    pessoas[contador] = new Aluno(matricula, nome, email, senha, cargo, turma);
                } 
                else if (cargo.equals("Geral")) {
                    pessoas[contador] = new Funcionario(matricula, nome, email, senha, cargo, setor);
                } 
                else {
                    pessoas[contador] = new Docente(matricula, nome, email, senha, cargo);
                }
                contador++;
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Erro em função: leArquivo");
        }
        
    }
    
    public void adicionaPessoaArray(Pessoa pessoa) {
        if (contador > pessoas.length) {
            System.out.println("Limite de pessoas atingido.");
            return;
        }
        if(matriculaExiste(pessoa.getMatricula())){
            System.out.println("Já existe alguém com essa matrícula");
            return;
        }
        pessoas[contador] = pessoa;
        contador++;
        crud.adicionaPessoaArquivo(pessoa);
    }
    public void removerPessoa(String matricula) {
        if(!matriculaExiste(matricula)){
            System.out.println("Pessoa com matrícula " + matricula + " não encontrada.");
            return;
        }
        for (int i = 0; i < contador; i++) {
            if (pessoas[i].getMatricula().equals(matricula)) {
                
                // desloca os elementos
                for (int j = i; j < contador - 1; j++) {
                    pessoas[j] = pessoas[j + 1];
                }

                pessoas[contador - 1] = null;
                contador--;

                crud.deletarPessoaArquivo(matricula);

                System.out.println("Pessoa removida.");
                return;
            }
        }
    }
    public void atualizarPessoa(String matricula, Pessoa novaPessoa) {
        for (int i = 0; i < contador; i++) {
            if (pessoas[i].getMatricula().equals(matricula)) {
                pessoas[i] = novaPessoa;
                crud.modificaPessoaArquivo(novaPessoa, matricula);
                return;
            }
        }
        System.out.println("Pessoa com matrícula " + matricula + " não encontrada.");
        
    }
    public void listarPessoas() {
        for (int i = 0; i < contador; i++) {
            pessoas[i].imprimir();
        }
    }
    public ArrayList<Pessoa> getListaPessoas() {
        ArrayList<Pessoa> lista = new ArrayList<>();
        for (int i = 0; i < contador; i++) {
            lista.add(pessoas[i]);
        }
        return lista;
    }
}