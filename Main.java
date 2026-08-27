import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Speed Typing App");

        frame.setSize(800, 500);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Title
        JLabel titleLabel = new JLabel(
                "Speed Typing Test",
                SwingConstants.CENTER
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        // Target text
        JTextArea textArea = new JTextArea();

        textArea.setFont(
                new Font("Arial", Font.PLAIN, 18)
        );

        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);

        textArea.setText(
                "Click Start to begin the typing test."
        );

        // Typing field
        JTextField typingField = new JTextField();

        typingField.setFont(
                new Font("Arial", Font.PLAIN, 18)
        );

        // Statistics
        JLabel timerLabel = new JLabel("Time: 60");
        JLabel correctLabel = new JLabel("Correct: 0");
        JLabel incorrectLabel = new JLabel("Incorrect: 0");
        JLabel wpmLabel = new JLabel("WPM: 0");
        JLabel accuracyLabel = new JLabel("Accuracy: 0%");

        // Start button
        JButton startButton = new JButton("Start");

        // Statistics panel
        JPanel statsPanel = new JPanel();

        statsPanel.add(timerLabel);
        statsPanel.add(correctLabel);
        statsPanel.add(incorrectLabel);
        statsPanel.add(wpmLabel);
        statsPanel.add(accuracyLabel);

        // Bottom panel
        JPanel bottomPanel =
                new JPanel(new BorderLayout(10, 10));

        bottomPanel.add(
                typingField,
                BorderLayout.CENTER
        );

        bottomPanel.add(
                startButton,
                BorderLayout.EAST
        );

        // South panel
        JPanel southPanel =
                new JPanel(new BorderLayout());

        southPanel.add(
                statsPanel,
                BorderLayout.NORTH
        );

        southPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );

        // Main layout
        panel.add(
                titleLabel,
                BorderLayout.NORTH
        );

        panel.add(
                new JScrollPane(textArea),
                BorderLayout.CENTER
        );

        panel.add(
                southPanel,
                BorderLayout.SOUTH
        );

        frame.add(panel);

        // Create the game
        new TypingGame(
                frame,
                textArea,
                typingField,
                timerLabel,
                correctLabel,
                incorrectLabel,
                wpmLabel,
                accuracyLabel,
                startButton
        );

        frame.setVisible(true);
    }
}