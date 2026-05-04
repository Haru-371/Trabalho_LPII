
package execucao;
import javax.swing.SwingUtilities;
import view.TelaInicial;
import crud.Dados;



public class Main extends javax.swing.JFrame {
    public static void main(String args[]) {

            Dados dados = new Dados();
            dados.leArquivo();

            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run(){
                    TelaInicial tel = new TelaInicial(dados);
                    tel.setVisible(true);
                }
            });  
            
        }

    }
    
 