import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        // Create the main window
        JFrame frame = new JFrame("Speed Typing App");

        // Set window size
        frame.setSize(800, 500);

        // Close the program when the window is closed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Center the window
        frame.setLocationRelativeTo(null);

        // Create the main panel
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Title
        JLabel titleLabel = new JLabel(
                "Speed Typing Test",
                SwingConstants.CENTER
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));

        // Text the user will eventually type
        JTextArea textArea = new JTextArea();

        textArea.setFont(new Font("Arial", Font.PLAIN, 18));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);

        textArea.setText(
                "The quick brown fox jumps over the lazy dog. " +
                "Practice typing to improve your speed and accuracy."
        );

        // Where the user will type
        JTextField typingField = new JTextField();

        typingField.setFont(new Font("Arial", Font.PLAIN, 18));

        // Start button
        JButton startButton = new JButton("Start");

        // Bottom section
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));

        bottomPanel.add(typingField, BorderLayout.CENTER);
        bottomPanel.add(startButton, BorderLayout.EAST);

        // Add components
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        // Add panel to window
        frame.add(panel);

        // Show window
        frame.setVisible(true);
    }
}