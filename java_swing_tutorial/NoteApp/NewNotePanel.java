package NoteApp;
import javax.swing.*;
import java.awt.*;
import java.io.*;

public class NewNotePanel extends JPanel {
    private final JTextArea noteArea;

    public NewNotePanel(NoteApp app, File dir) {
        setLayout(new BorderLayout());

        noteArea = new JTextArea();
        JButton saveBtn = new JButton("Save");
        JButton backBtn = new JButton("Back");

        saveBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Enter file name:");
            if (name == null || name.isBlank()) return;
            try (PrintWriter out = new PrintWriter(new FileWriter(new File(dir, name + ".txt")))) {
                out.write(noteArea.getText());
                JOptionPane.showMessageDialog(this, "Note saved!");
                app.showMenu();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving note.");
            }
        });

        backBtn.addActionListener(e -> app.showMenu());

        JPanel buttons = new JPanel();
        buttons.add(saveBtn);
        buttons.add(backBtn);

        add(new JScrollPane(noteArea), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }
}