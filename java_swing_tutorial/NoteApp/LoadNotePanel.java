package NoteApp;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.Objects;

public class LoadNotePanel extends JPanel {
    private final JTextArea textArea;
    private String selectedFileName;

    public LoadNotePanel(NoteApp app, File dir) {
        setLayout(new BorderLayout());

        String[] files = Objects.requireNonNull(dir.list((d, name) -> name.endsWith(".txt")));
        selectedFileName = (String) JOptionPane.showInputDialog(this, "Select note:",
                "Load Note", JOptionPane.PLAIN_MESSAGE, null, files, files.length > 0 ? files[0] : null);

        textArea = new JTextArea();

        if (selectedFileName != null) {
            try (BufferedReader reader = new BufferedReader(new FileReader(new File(dir, selectedFileName)))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    textArea.append(line + "\n");
                }
            } catch (IOException ex) {
                textArea.setText("Error loading file.");
            }
        } else {
            textArea.setText("No file selected.");
        }

        JButton saveBtn = new JButton("Save Changes");
        saveBtn.addActionListener(e -> {
            if (selectedFileName != null) {
                try (PrintWriter writer = new PrintWriter(new FileWriter(new File(dir, selectedFileName)))) {
                    writer.write(textArea.getText());
                    JOptionPane.showMessageDialog(this, "Note updated.");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error updating note.");
                }
            }
        });

        JButton deleteBtn = new JButton("Delete Note");
        deleteBtn.addActionListener(e -> {
            if (selectedFileName != null) {
                int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this note?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    File f = new File(dir, selectedFileName);
                    if (f.delete()) {
                        JOptionPane.showMessageDialog(this, "Note deleted.");
                        app.showMenu();
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to delete note.");
                    }
                }
            }
        });

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> app.showMenu());

        JPanel btnPanel = new JPanel();
        btnPanel.add(saveBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(backBtn);

        add(new JScrollPane(textArea), BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
    }
}