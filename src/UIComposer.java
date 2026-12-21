// this object is resposible for composing the ui elements.
package src;

import javax.swing.JComponent;

import src.UIComponents.RepoViewer;
public class UIComposer extends JComponent{
    RepoViewer rv;
    public UIComposer(){
        rv = new RepoViewer();
        rv.paintImmediately(rv.getBounds());
    }


}
