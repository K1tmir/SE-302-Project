package edu.se302.examscheduler.ui;

import edu.se302.examscheduler.io.ImportFiles;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.event.KeyEvent;
import java.io.File;
import java.nio.file.Path;
import java.util.Arrays;

/**
 * One row per input file with a read-only field and a Browse... button (.csv/.txt filter).
 * Import is enabled when all four files are chosen; on errors the dialog stays open (design 5.2).
 */
public final class ImportDialog extends JDialog {

    private static final String[] NAMES = {"Students file", "Courses file", "Attendance lists file", "Classrooms file"};

    private final JTextField[] fields = new JTextField[NAMES.length];
    private final JButton importButton = new JButton("Import");
    private File directory;

    public ImportDialog(Frame owner, AppController controller, ImportFiles lastFiles) {
        super(owner, "Import Files", true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        Path[] last = lastFiles == null ? new Path[NAMES.length] : new Path[] {
            lastFiles.students(), lastFiles.courses(), lastFiles.attendance(), lastFiles.classrooms()};

        // three columns, so that the labels, fields and buttons line up
        JPanel labels = new JPanel(new GridLayout(0, 1, 0, 6));
        JPanel fieldColumn = new JPanel(new GridLayout(0, 1, 0, 6));
        JPanel buttonColumn = new JPanel(new GridLayout(0, 1, 0, 6));
        for (int i = 0; i < NAMES.length; i++) {
            fields[i] = new JTextField(40);
            fields[i].setEditable(false);
            JLabel label = new JLabel(NAMES[i]);
            label.setLabelFor(fields[i]);
            JButton browse = new JButton("Browse...");
            browse.setToolTipText("Choose the " + NAMES[i].toLowerCase());
            int index = i;
            browse.addActionListener(e -> browse(index));
            labels.add(label);
            fieldColumn.add(fields[i]);
            buttonColumn.add(browse);
        }
        JPanel form = new JPanel(new BorderLayout(8, 0));
        form.add(labels, BorderLayout.WEST);
        form.add(fieldColumn, BorderLayout.CENTER);
        form.add(buttonColumn, BorderLayout.EAST);

        importButton.setToolTipText("Import the four files");
        importButton.addActionListener(e -> {
            if (controller.importFiles(new ImportFiles(path(0), path(1), path(2), path(3)))) {
                dispose();
            }
        });
        JButton cancel = new JButton("Cancel");
        cancel.setToolTipText("Close without importing");
        cancel.addActionListener(e -> dispose());
        JButton help = new JButton("Help");
        help.setToolTipText("Show the format of the input files");
        help.addActionListener(e -> controller.openHelp("file-formats.html"));
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        buttons.add(importButton);
        buttons.add(cancel);
        buttons.add(help);

        JPanel content = new JPanel(new BorderLayout(0, 12));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(form, BorderLayout.CENTER);
        content.add(buttons, BorderLayout.SOUTH);
        setContentPane(content);
        getRootPane().setDefaultButton(importButton);
        getRootPane().registerKeyboardAction(e -> dispose(), KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);
        pack();
        // set after pack(), so that a long path scrolls to show its file name
        for (int i = 0; i < NAMES.length; i++) {
            setFile(i, last[i]);
        }
        setLocationRelativeTo(owner);
    }

    private void browse(int index) {
        JFileChooser chooser = new JFileChooser(directory);
        chooser.setDialogTitle("Choose the " + NAMES[index].toLowerCase());
        chooser.setFileFilter(new FileNameExtensionFilter("CSV and text files (*.csv, *.txt)", "csv", "txt"));
        if (path(index) != null) {
            chooser.setSelectedFile(path(index).toFile());
        }
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            directory = file.getParentFile();
            setFile(index, file.toPath());
        }
    }

    private void setFile(int index, Path file) {
        String text = file == null ? "" : file.toString();
        fields[index].setText(text);
        fields[index].setToolTipText(file == null ? null : text);
        importButton.setEnabled(Arrays.stream(fields).noneMatch(field -> field.getText().isEmpty()));
    }

    private Path path(int index) {
        String text = fields[index].getText();
        return text.isEmpty() ? null : Path.of(text);
    }
}
