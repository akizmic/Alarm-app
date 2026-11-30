
package com.aaronliu.alarmapp.ui;

import com.aaronliu.alarmapp.puzzle.PuzzleGenerator;

import com.codename1.ui.Button;
import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.TextField;
import com.codename1.ui.layouts.BoxLayout;

public class PuzzleScreen extends Form {

    private PuzzleGenerator puzzleGenerator;

    private Label questionLabel;
    private Label statusLabel;

    private TextField answerField;
    private Button submitButton;

    // Allows HomeScreen to provide the action that 
    // executes when the user successfully solves the puzzle.
    private Runnable onCorrectAnswer;

    public PuzzleScreen(Runnable onCorrectAnswer) {
        super("Solve the Puzzle", BoxLayout.y());
        getContentPane().setUIID("AppContent");
        this.onCorrectAnswer = onCorrectAnswer;

        puzzleGenerator = new PuzzleGenerator();

        questionLabel = new Label();
        statusLabel = new Label("Enter your answer");

        answerField = new TextField();
        answerField.setHint("Your answer");
        answerField.setConstraint(TextField.NUMERIC);

        submitButton = new Button("Submit Answer");

        generateNewPuzzle();

        add(new Label("Solve this problem to stop the alarm!"));
        add(questionLabel);
        add(answerField);
        add(submitButton);
        add(statusLabel);

        submitButton.addActionListener(event ->
                checkAnswer());
    }

    private void generateNewPuzzle() {
        puzzleGenerator.generatePuzzle();

        questionLabel.setText(
                puzzleGenerator.getQuestion()
        );
    }

    private void checkAnswer() {
        String userInput = answerField.getText().trim();

        if (userInput.isEmpty()) {
            statusLabel.setText("Please enter an answer.");
            return;
        }

        try {
            int userAnswer = Integer.parseInt(userInput);

            if (puzzleGenerator.checkAnswer(userAnswer)) {
                statusLabel.setText("Correct! Alarm stopped!");

                submitButton.setEnabled(false);

                if (onCorrectAnswer != null) {
                    onCorrectAnswer.run();
                }

            } else {
                statusLabel.setText("Incorrect! Try again.");
                answerField.clear();
            }

        } catch (NumberFormatException e) {
            statusLabel.setText("Please enter a valid number.");
        }
    }
}
