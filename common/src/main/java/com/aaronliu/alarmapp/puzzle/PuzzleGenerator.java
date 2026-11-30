
package com.aaronliu.alarmapp.puzzle;

import java.util.Random;

public class PuzzleGenerator {

    private final Random random = new Random();

    private String question;
    private int answer;

    public void generatePuzzle() {
        int firstNumber = random.nextInt(20) + 1;
        int secondNumber = random.nextInt(20) + 1;

        // Randomly selects addition, subtraction, or multiplication.
        int operation = random.nextInt(3);

        if (operation == 0) {
            question = firstNumber + " + " + secondNumber;
            answer = firstNumber + secondNumber;

        } else if (operation == 1) {
            // Ensure subtraction always produces a nonnegative answer.
            int larger = Math.max(firstNumber, secondNumber);
            int smaller = Math.min(firstNumber, secondNumber);

            question = larger + " - " + smaller;
            answer = larger - smaller;

        } else {
            question = firstNumber + " x " + secondNumber;
            answer = firstNumber * secondNumber;
        }
    }

    public String getQuestion() {
        return question;
    }

    public boolean checkAnswer(int userAnswer) {
        return userAnswer == answer;
    }
}
