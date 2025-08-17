//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class QuizApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Questions, options, and correct answers
        String[] questions = {
                "1. What is the capital of India?",
                "2. Who is known as the Father of the Nation in India?",
                "3. What is the largest planet in our solar system?",
                "4. What is the square root of 64?",
                "5. Which programming language is known as platform-independent?"
        };

        String[][] options = {
                {"a) Mumbai", "b) Delhi", "c) Kolkata", "d) Chennai"},
                {"a) Jawaharlal Nehru", "b) Mahatma Gandhi", "c) Subhas Chandra Bose", "d) Bhagat Singh"},
                {"a) Earth", "b) Mars", "c) Jupiter", "d) Saturn"},
                {"a) 6", "b) 7", "c) 8", "d) 9"},
                {"a) Python", "b) C++", "c) Java", "d) Ruby"}
        };

        char[] correctAnswers = {'b', 'b', 'c', 'c', 'c'};

        int score = 0;

        System.out.println("Welcome to the Quiz Application!");
        System.out.println("Answer the following questions by typing the option letter (a/b/c/d):\n");

        // Loop through questions
        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Your answer: ");
            char answer = scanner.next().toLowerCase().charAt(0);

            // Check if the answer is correct
            if (answer == correctAnswers[i]) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! The correct answer was: " + correctAnswers[i] + "\n");
            }
        }

        // Display final score
        System.out.println("Quiz Over! Your final score is: " + score + "/" + questions.length);

        scanner.close();
    }
}
