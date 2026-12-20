package edu.se302.examscheduler.ui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.event.KeyEvent;

/**
 * Version, team and course information.
 */
public final class AboutDialog extends JDialog {

    public AboutDialog(Frame owner) {
        super(owner, "About Exam Scheduler", true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JLabel text = new JLabel("<html><h2>Exam Scheduler</h2>"
                + "Version 1.0<br><br>"
                + "SE 302 Principles of Software Engineering, Section 2, Team 10<br>"
                + "İzmir University of Economics<br><br>"
                + "<b>Team</b><br>"
                + "Arda Karaman<br>Arman Şener<br>Atakan Yılmaz<br>"
                + "Burak Can Yılmaz<br>Dilek Şimal Aydın<br>Murat Emir Selvi</html>");
        JButton close = new JButton("Close");
        close.addActionListener(e -> dispose());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        buttons.add(close);

        JPanel content = new JPanel(new BorderLayout(0, 12));
        content.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        content.add(text, BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);
        setContentPane(content);
        getRootPane().setDefaultButton(close);
        getRootPane().registerKeyboardAction(e -> dispose(), KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);
        pack();
        setLocationRelativeTo(owner);
    }
}
