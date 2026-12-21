package src;

import javax.swing.*;
public class App extends JFrame{
    JMenuBar bar = new JMenuBar();
    JMenu menu = new JMenu("repository");
    JMenuItem item = new JMenuItem("status");
    JTextArea textArea = new JTextArea();
    public App(){
        bar.add(menu);
        menu.add(item);
        this.setJMenuBar(bar);
        this.setSize(500,500);
        this.setLocationRelativeTo(null);
        item.addActionListener((ea)->{
            GitWorker gw = new GitWorker();
            textArea = gw.getTextArea();
            this.add(textArea);
        });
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
