package pl.expert;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        ExpertSystem system = new ExpertSystem();
        SwingUtilities.invokeLater(() -> new MainWindow(system).setVisible(true));
    }
}
