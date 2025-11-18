import javax.swing.*;

public class App {
    public static void main(String[] args){
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Instantiate and display the GUI
                RockPaperScissorGUI rockPaperScissorGUI = new RockPaperScissorGUI();
                rockPaperScissorGUI.setVisible(true);
            }
        });
    }
}
