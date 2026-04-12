
package execucao;
import javax.swing.SwingUtilities;
import view.telaInicial;



public class Main extends javax.swing.JFrame {
    public static void main(String args[]) {
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run(){
                    telaInicial tel = new telaInicial();
                    tel.setVisible(true);
                }
            });  
            
        }
    }
    
 