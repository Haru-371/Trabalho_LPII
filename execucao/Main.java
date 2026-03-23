
package execucao;
import crud.Dados;
import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Dados dados = new Dados();
        dados.leArquivo();
        dados.listarPessoas();
    }
}