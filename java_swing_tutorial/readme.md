# Java Swing Complete Guide with Examples

This README provides a complete guide to building GUI applications in Java using **Swing**. It includes explanations and working examples for components like `JFrame`, `JPanel`, `JLabel`, `JButton`, `JTextField`, `JTextArea`, handling events (ActionEvent, MouseEvent, KeyEvent), managing layouts, switching panels, and changing colors.

---

## Table of Contents

1. [Getting Started](#getting-started)
2. [Core Components](#core-components)
3. [Adding Components Together](#adding-components-together)
4. [Clearing Frame and Replacing Panels](#clearing-frame-and-replacing-panels)
5. [Event Handling](#event-handling)
6. [Changing Colors](#changing-colors)
7. [Layouts in Swing](#layouts-in-swing)
8. [Mini Project - Simple Note App](#mini-project---simple-note-app)

---

## Getting Started

```java
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Swing Example");
            frame.setSize(400, 300);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
```

---

## Core Components

### JFrame

Main window container.

### JPanel

A generic container to group components.

### JLabel

A text label.

```java
JLabel label = new JLabel("Hello, Swing!");
```

### JButton

A clickable button.

```java
JButton button = new JButton("Click Me");
```

### JTextField

Single-line text input.

```java
JTextField textField = new JTextField(20);
```

### JTextArea

Multi-line text input.

```java
JTextArea textArea = new JTextArea(5, 20);
```

---

## Adding Components Together

```java
JPanel panel = new JPanel();
JLabel label = new JLabel("Enter Name:");
JTextField nameField = new JTextField(15);
JButton submit = new JButton("Submit");

panel.add(label);
panel.add(nameField);
panel.add(submit);

frame.add(panel); // add panel to frame
```

---

## Clearing Frame and Replacing Panels

```java
frame.getContentPane().removeAll();
JPanel newPanel = new JPanel();
newPanel.add(new JLabel("New Panel!"));
frame.add(newPanel);
frame.revalidate();
frame.repaint();
```

---

## Event Handling

### ActionListener (Button Click)

```java
button.addActionListener(e -> {
    System.out.println("Button clicked!");
});
```

### MouseListener (All Methods)

```java
panel.addMouseListener(new MouseListener() {
    public void mouseClicked(MouseEvent e) {
        System.out.println("Mouse clicked at: " + e.getPoint());
    }
    public void mousePressed(MouseEvent e) {
        System.out.println("Mouse pressed");
    }
    public void mouseReleased(MouseEvent e) {
        System.out.println("Mouse released");
    }
    public void mouseEntered(MouseEvent e) {
        System.out.println("Mouse entered");
    }
    public void mouseExited(MouseEvent e) {
        System.out.println("Mouse exited");
    }
});
```

Alternatively, use `MouseAdapter` to override only necessary methods:

```java
panel.addMouseListener(new MouseAdapter() {
    public void mouseClicked(MouseEvent e) {
        System.out.println("Mouse clicked (Adapter)");
    }
});
```

### KeyListener

```java
textField.addKeyListener(new KeyAdapter() {
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            System.out.println("Enter pressed!");
        }
    }
});
```

---

## Changing Colors

```java
panel.setBackground(Color.LIGHT_GRAY);
label.setForeground(Color.BLUE);
```

---

## Layouts in Swing

### FlowLayout (Default)

```java
panel.setLayout(new FlowLayout());
```

### BorderLayout

```java
frame.setLayout(new BorderLayout());
frame.add(new JButton("North"), BorderLayout.NORTH);
frame.add(new JButton("South"), BorderLayout.SOUTH);
```

### GridLayout

```java
panel.setLayout(new GridLayout(2, 2));
```

### GridBagLayout (Advanced Layout)

```java
panel.setLayout(new GridBagLayout());
GridBagConstraints gbc = new GridBagConstraints();

// Add label
gbc.gridx = 0;
gbc.gridy = 0;
panel.add(new JLabel("Username:"), gbc);

// Add text field
gbc.gridx = 1;
textField = new JTextField(15);
panel.add(textField, gbc);

// Add button
gbc.gridx = 0;
gbc.gridy = 1;
gbc.gridwidth = 2;
panel.add(new JButton("Login"), gbc);
```

---

## Final Tip

Always use `SwingUtilities.invokeLater()` for creating UI to ensure thread safety:

```java
SwingUtilities.invokeLater(() -> {
    // create and show GUI
});
```

---

## Mini Project - Component-Based Note App

This mini-project demonstrates how to build a clean, modular note-taking application using separate classes for each panel. Features:

* Menu with options: `New Note`, `Load Existing Note`, `Exit`
* Each note is saved in a separate file in a `notes` directory
* Components are split into separate classes for maintainability

### Project Structure

```
NoteApp.java          // Main application class
MenuPanel.java        // Main menu panel with 3 buttons
NewNotePanel.java     // Panel for writing and saving notes
LoadNotePanel.java    // Panel for selecting and loading notes
```

### NoteApp.java

```java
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
```

### MenuPanel.java

```java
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
```

### NewNotePanel.java

```java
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
```

### LoadNotePanel.java

````java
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
                    textArea.append(line + "
");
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
````

---

This component-based structure helps in creating scalable and maintainable Swing applications. Each class is responsible for one task (Single Responsibility Principle), improving readability and testability.
This mini-project demonstrates how to build a basic note-taking application with the following features:

* Menu with three buttons: `New Note`, `Load Existing Note`, `Exit`
* Ability to write and save a new note to a file
* Load and view existing notes

---

This guide provides the essentials to get started with building interactive GUI applications using Java Swing. You can mix and extend these examples to create more advanced interfaces.
