// this object is the App skeleton.
package src;

import java.awt.BorderLayout;
import javax.swing.*;
public class App extends JFrame{
    JMenuBar bar = new JMenuBar();
    JMenu menu = new JMenu("repository");
    JMenuItem item = new JMenuItem("status");
    JTextArea textArea = new JTextArea();
    UIComposer uiComposer = new UIComposer();
    GitWorker gitWorker = new GitWorker();
    public App(){
        bar.add(menu);
        menu.add(item);
        this.add(uiComposer.rv, BorderLayout.CENTER);
        this.setJMenuBar(bar);
        item.addActionListener((ea)->{
            textArea = gitWorker.getTextArea();
            this.add(textArea,BorderLayout.EAST);
        });
        this.setSize(500,500);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
    public static void main(String args[]){
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new App();
            }
        });
    }
}
