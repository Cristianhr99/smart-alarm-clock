package model;

import java.util.Random;

public class MathChallenge {

    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 10;

    private int operand1;
    private int operand2;
    private int correctAnswer;

    public MathChallenge() {
        generateChallenge();
    }

    // Genera una nueva operación matemática
    private void generateChallenge() {

        Random random = new Random();

        operand1 = random.nextInt(MAX_VALUE) + MIN_VALUE;
        operand2 = random.nextInt(MAX_VALUE) + MIN_VALUE;

        correctAnswer = operand1 + operand2;
    }

    // Devuelve la pregunta para mostrar al usuario
    public String getQuestion() {
        return String.format(
                "¿Cuánto es %d + %d?",
                operand1,
                operand2);
    }

    // Comprueba si la respuesta es correcta
    public boolean verifyAnswer(int userAnswer) {
        return correctAnswer == userAnswer;
    }

    // Método opcional para depuración o futuras ampliaciones
    public int getCorrectAnswer() {
        return correctAnswer;
    }
}