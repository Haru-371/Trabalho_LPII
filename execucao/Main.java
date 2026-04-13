
package execucao;
import javax.swing.SwingUtilities;
import view.telaInicial;
import crud.Dados;



public class Main extends javax.swing.JFrame {
    public static void main(String args[]) {

            Dados dados = new Dados();
            dados.leArquivo();

            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run(){
                    telaInicial tel = new telaInicial(dados);
                    tel.setVisible(true);
                }
            });  
            
        }

    }
    
 