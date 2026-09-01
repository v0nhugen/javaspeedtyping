import javax.swing.*;

public class TypingGame {

    private final JTextArea textArea;
    private final JTextField typingField;

    private final JLabel timerLabel;
    private final JLabel correctLabel;
    private final JLabel incorrectLabel;
    private final JLabel wpmLabel;
    private final JLabel accuracyLabel;

    private final JButton startButton;

    private final JFrame frame;

    private Timer timer;

    private int timeLeft = 60;

    public TypingGame(
            JFrame frame,
            JTextArea textArea,
            JTextField typingField,
            JLabel timerLabel,
            JLabel correctLabel,
            JLabel incorrectLabel,
            JLabel wpmLabel,
            JLabel accuracyLabel,
            JButton startButton,
            JComboBox<String> difficultyLevelButton
    ) {

        this.frame = frame;
        this.textArea = textArea;
        this.typingField = typingField;

        this.timerLabel = timerLabel;
        this.correctLabel = correctLabel;
        this.incorrectLabel = incorrectLabel;
        this.wpmLabel = wpmLabel;
        this.accuracyLabel = accuracyLabel;

        this.startButton = startButton;

        createTimer();
        setupStartButton();
        selectDificultyButton();
    }

    private void createTimer() {

        timer = new Timer(1000, e -> {

            timeLeft--;

            timerLabel.setText("Time: " + timeLeft);

            if (timeLeft <= 0) {
                finishGame();
            }
        });
    }

    private void setupStartButton() {
        startButton.addActionListener(e -> startGame());
    }

    private void startGame() {

        timeLeft = 60;

        timerLabel.setText("Time: 60");

        textArea.setText(TextProvider.getRandomText());

        typingField.setText("");
        typingField.setEnabled(true);
        typingField.requestFocus();

        correctLabel.setText("Correct: 0");
        incorrectLabel.setText("Incorrect: 0");

        wpmLabel.setText("WPM: 0");
        accuracyLabel.setText("Accuracy: 0%");

        startButton.setEnabled(false);
        startButton.setText("Testing...");

        timer.start();
    }

    private final JComboBox<String> difficultyLevel;

    public

    private void finishGame() {

        timer.stop();

        typingField.setEnabled(false);

        calculateResults();

        startButton.setEnabled(true);
        startButton.setText("Restart");

        JOptionPane.showMessageDialog(
                frame,
                "Time's up!\n\n" +
                wpmLabel.getText() + "\n" +
                accuracyLabel.getText()
        );
    }

    private void calculateResults() {

        String targetText = textArea.getText();
        String typedText = typingField.getText();

        int correct = 0;
        int incorrect = 0;

        for (int i = 0; i < typedText.length(); i++) {

            if (i < targetText.length()
                    && typedText.charAt(i) == targetText.charAt(i)) {

                correct++;

            } else {

                incorrect++;
            }
        }

        correctLabel.setText("Correct: " + correct);
        incorrectLabel.setText("Incorrect: " + incorrect);

        int wpm = correct / 5;

        int totalTyped = correct + incorrect;

        double accuracy = 0;

        if (totalTyped > 0) {
            accuracy = ((double) correct / totalTyped) * 100;
        }

        wpmLabel.setText("WPM: " + wpm);

        accuracyLabel.setText(
                String.format("Accuracy: %.1f%%", accuracy)
        );
    }
}