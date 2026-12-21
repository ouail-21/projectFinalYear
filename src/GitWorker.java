// this object is resposible for executing the git command in the background.
package src;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;
import javax.swing.SwingWorker;
import javax.swing.*;
public class GitWorker extends SwingWorker<Void, String>{
    private JTextArea textField = new JTextArea();
    public GitWorker(){
        try{
            this.doInBackground();
            this.getTextArea();
        }catch(Exception e){
            System.out.println(e);
        }
    }
    @Override
    protected Void doInBackground() throws Exception{
        ProcessBuilder processBuilder = new ProcessBuilder("git", "status");
        Process process = processBuilder.start();
        BufferedReader br = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String line;
        while ((line = br.readLine()) != null) {
            publish(line);
        }
        br.close();
        return null;
    }
    @Override
    protected void process(List<String> chunks){
        for(String chunk : chunks){
            textField.append(chunk + "\n");
        }
    }
    JTextArea getTextArea(){
        return this.textField;
    }
}
