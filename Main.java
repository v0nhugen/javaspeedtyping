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

        // Statistics - Correct and Incorrect characters
        JLabel correctLabel = new JLabel("Correct: 0");
        JLabel incorrectLabel = new JLabel("Incorrect: 0");
        JLabel timerLabel = new JLabel("Time: 60s");
        JLabel wpmLabel = new JLabel("WPM: 0");
        JLabel accuracyLabel = new JLabel("Accuracy: 0%");

        int[] timeLeft = {60}; // 60 seconds countdown

        Timer timer = new Timer(1000, e -> {

            timeLeft[0]--;
            timerLabel.setText("Time: " + timeLeft[0] + "s left");

            if (timeLeft[0] <= 0) {
                ((Timer) e.getSource()).stop();
                typingField.setEnabled(false);
                
                String typedText = typingField.getText();
                int correct = 0;
                int incorrect = 0;

                String targetText = textArea.getText();

                for (int i = 0; i < typedText.length(); i++) {

                    if (i < targetText.length()
                            && typedText.charAt(i) == targetText.charAt(i)) {

                        correct++;

                    } else {

                        incorrect++;
                    }
                }
                
                int wpm = correct / 5; // Calculate WPM
                int totalTyped = correct + incorrect; // Calculate Accuracy
                double accuracy = 0;
                if (totalTyped > 0) {
                    accuracy = ((double) correct / totalTyped) * 100;
                }

                wpmLabel.setText("WPM: " + wpm);
                accuracyLabel.setText(
                    String.format("Accuracy: %.1f%%", accuracy)
                );

                JOptionPane.showMessageDialog(
                        frame,
                        "Time's up!\n\n" +
                        "WPM: " + wpm + "\n" +
                        String.format("Accuracy: %.1f%%", accuracy)
                );
            }
        });

        typingField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {

            private void updateStats() {
                
                String targetText = textArea.getText();
                String typedText = typingField.getText();

                int correctCount = 0;
                int incorrectCount = 0;

                for (int i = 0; i < typedText.length(); i++) {
                    if (i < targetText.length() && typedText.charAt(i) == targetText.charAt(i)) {
                        correctCount++;
                    } else {
                        incorrectCount++;
                    }
                }

                correctLabel.setText("Correct: " + correctCount);
                incorrectLabel.setText("Incorrect: " + incorrectCount);
            }
            
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                updateStats();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                updateStats();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                updateStats();
            }
        });

        // Start button
        JButton startButton = new JButton("Start");

        // When the start button is clicked, clear the typing field and focus on it
        startButton.addActionListener(e -> {
            typingField.setText("");
            typingField.requestFocus();
            startButton.setEnabled(false);
            typingField.requestFocus();

            startButton.setEnabled(false);
            startButton.setText("Started!");

            timer.start();
        });

        // Bottom section
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        JPanel statsPanel = new JPanel();

        statsPanel.add(timerLabel);
        statsPanel.add(correctLabel);
        statsPanel.add(incorrectLabel);
        statsPanel.add(wpmLabel);
        statsPanel.add(accuracyLabel);

        bottomPanel.add(typingField, BorderLayout.CENTER);
        bottomPanel.add(startButton, BorderLayout.EAST);

        JPanel southPanel = new JPanel(new BorderLayout());

        southPanel.add(statsPanel, BorderLayout.NORTH);
        southPanel.add(bottomPanel, BorderLayout.SOUTH);
        panel.add(southPanel, BorderLayout.SOUTH);

        // Add components
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        panel.add(southPanel, BorderLayout.SOUTH);

        // Add panel to window
        frame.add(panel);

        // Show window
        frame.setVisible(true);
    }
}