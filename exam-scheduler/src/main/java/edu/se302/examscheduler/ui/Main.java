package edu.se302.examscheduler.ui;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Starts the application with the system look and feel on the Swing event thread. */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // keep the default look and feel
        }
        SwingUtilities.invokeLater(() -> {
            AppState state = new AppState();
            AppController controller = new AppController(state);
            MainWindow window = new MainWindow(state, controller);
            controller.setMainWindow(window);
            window.setVisible(true);
        });
    }
}
