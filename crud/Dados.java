package crud;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import model.*;

public class Dados {
    //Atributos
    private Pessoa[] pessoas;
    private int contador;

    public Dados() {
        pessoas = new Pessoa[400];
        contador = 0;
    }

    public void leArquivo() throws FileNotFoundException{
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
    }
    
    // private Pessoa pedirDadosNovapessoa() {

    //     Scanner sc = new Scanner(System.in);

    //     System.out.print("Matrícula: ");
    //     String matricula = sc.nextLine();
    //     System.out.print("Nome: ");
    //     String nome = sc.nextLine();
    //     System.out.print("Email: ");
    //     String email = sc.nextLine();
    //     System.out.print("Senha: ");
    //     String senha = sc.nextLine();
    //     System.out.print("Cargo: ");
    //     String cargo = sc.nextLine();
    //     System.out.print("Turma: ");
    //     String turma = sc.nextLine();
    //     System.out.print("Setor: ");
    //     String setor = sc.nextLine();
    //     Pessoa novapessoa;

    //     if (cargo.equals("Discente")) {
    //         novapessoa = new Aluno(matricula, nome, email, senha, cargo, turma);
    //     } 
    //     else if (cargo.equals("Geral")) {
    //         novapessoa = new Funcionario(matricula, nome, email, senha, cargo, setor);
    //     } 
    //     else {
    //         novapessoa = new Docente(matricula, nome, email, senha, cargo);
    //     }

    //     return novapessoa;
    // }

    private void adicionaPessoaArray(Pessoa pessoa) {
        if (contador < pessoas.length) {
            pessoas[contador] = pessoa;
            contador++;
        } else {
            System.out.println("Limite de pessoas atingido.");
        }
    }

    // public Pessoa adicionaPessoa(){
    //     Pessoa novapessoa = pedirDadosNovapessoa();
    //     adicionaPessoaArray(novapessoa);

    //     return novapessoa;
    // }

    public void removerPessoa(String matricula) {
        for (int i = 0; i < contador; i++) {
            if (pessoas[i].getMatricula().equals(matricula)) {
                pessoas[contador - 1] = null; // Limpa a última posição
                contador--;
                return;
            }
        }
        System.out.println("Pessoa com matrícula " + matricula + " não encontrada.");
    }

    public void atualizarPessoa(String matricula, Pessoa novaPessoa) {
        for (int i = 0; i < contador; i++) {
            if (pessoas[i].getMatricula().equals(matricula)) {
                pessoas[i] = novaPessoa;
                return;
            }
        }
        System.out.println("Pessoa com matrícula " + matricula + " não encontrada.");
    }
    
    public Pessoa buscarPessoa(String matricula) {
        for (int i = 0; i < contador; i++) {
            if (pessoas[i].getMatricula().equals(matricula)) {
                return pessoas[i];
            }
        }
        System.out.println("Pessoa com matrícula " + matricula + " não encontrada.");
        return null;
    }

    public void listarPessoas() {
        for (int i = 0; i < contador; i++) {
            pessoas[i].imprimir();
        }
    }
}