
package execucao;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import view.tela1;



public class Main extends javax.swing.JFrame {
    public static void main(String args[]) {
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run(){
  
                    tela1 tel = new tela1();

                    tel.setVisible(true);
                }
            });        
        }
    }
    
 