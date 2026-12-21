// this object is resposible for representing and managing the visual view of the repo.
package src.UIComponents;

import java.awt.*;
import javax.swing.*;
/**
 * RepoViewer
 */
public class RepoViewer extends JPanel{
    public RepoViewer(){
        setBorder(
         BorderFactory.createLineBorder(Color.RED, 5));
        this.setBounds(20,20,50,50);
        this.setVisible(true);
    }
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        g.drawRect(((int)this.getX()),((int)this.getY()),((int)this.getWidth()),((int)this.getHeight()));
    }
}
