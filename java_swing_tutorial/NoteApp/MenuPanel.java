package NoteApp;

import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {
    public MenuPanel(NoteApp app) {
        setLayout(new GridLayout(3, 1, 10, 10));

        JButton newBtn = new JButton("New Note");
        JButton loadBtn = new JButton("Load Existing Note");
        JButton exitBtn = new JButton("Exit");

        newBtn.addActionListener(e -> app.showNewNotePanel());
        loadBtn.addActionListener(e -> app.showLoadNotePanel());
        exitBtn.addActionListener(e -> System.exit(0));

        add(newBtn);
        add(loadBtn);
        add(exitBtn);
    }
}