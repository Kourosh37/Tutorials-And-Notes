package NoteApp;

import javax.swing.*;
import java.io.File;

public class NoteApp {
    private final JFrame frame;
    private final File notesDir = new File("notes");

    public NoteApp() {
        frame = new JFrame("Note App");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        if (!notesDir.exists()) notesDir.mkdir();

        showMenu();
        frame.setVisible(true);
    }

    public void showMenu() {
        frame.setContentPane(new MenuPanel(this));
        frame.revalidate();
    }

    public void showNewNotePanel() {
        frame.setContentPane(new NewNotePanel(this, notesDir));
        frame.revalidate();
    }

    public void showLoadNotePanel() {
        frame.setContentPane(new LoadNotePanel(this, notesDir));
        frame.revalidate();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NoteApp::new);
    }
}