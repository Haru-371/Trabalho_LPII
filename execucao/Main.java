
package execucao;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import model.*;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {

        File arquivo = new File("pessoal.csv");
        Scanner sc = new Scanner(arquivo);

        if (sc.hasNextLine()) {
            sc.nextLine(); // ignora a primeira linha (cabeçalho)
        }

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



            Pessoa p;

            if (cargo.equalsIgnoreCase("discente")) {
                p = new Aluno(matricula, nome, email, senha, cargo, turma);
            } 
            else if (cargo.equalsIgnoreCase("geral")) {
                p = new Funcionario(matricula, nome, email, senha, cargo, setor);
            } 
            else {
                p = new Pessoa(matricula, nome, email, senha, cargo);
            }

            // Exemplo de uso
            System.out.println("Nome: " + p.getNome() + "\tCargo: " + p.getCargo());
        }

        sc.close();
    }
}