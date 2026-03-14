import java.util.Scanner;

/**
 * A simple vocabulary quiz game.
 * The program asks the user for their name and how many questions
 * they want to answer, then quizzes them on basic English words.
 * At the end, it prints how many answers were correct and the final score.
 */
public class VocabularyQuiz {
    public static void main(String[] args) {
        // Create a Scanner so we can read what the user types on the keyboard
        Scanner input = new Scanner(System.in);

        // List of vocabulary questions written in Korean.
        // Each question asks for the matching English word.
        String[] questions = {
            "What is the English word for '사과'?",
            "What is the English word for '학교'?",
            "What is the English word for '물'?",
            "What is the English word for '책'?",
            "What is the English word for '강아지'?"
        };

        // Matching list of correct English answers.
        // The answer at index i corresponds to the question at index i.
        String[] answers = {
            "apple",
            "school",
            "water",
            "book",
            "dog"
        };

        // Welcome message explaining what the program does.
        System.out.println("Welcome to the Vocabulary Quiz!");
        System.out.println("You will be asked to give the English words for some Korean words.");
        System.out.println();

        // Ask the user for their name so we can include it in the summary.
        System.out.print("Please enter your name: ");
        String name = input.nextLine();

        // Ask how many questions the user wants to answer.
        System.out.print("How many questions would you like to answer? ");

        int requestedQuestions = 0;
        boolean validNumber = false;

        // Keep asking until the user types a valid whole number greater than zero.
        while (!validNumber) {
            String line = input.nextLine();

            try {
                requestedQuestions = Integer.parseInt(line);

                if (requestedQuestions <= 0) {
                    System.out.print("Please enter a positive number: ");
                } else {
                    validNumber = true;
                }
            } catch (NumberFormatException ex) {
                System.out.print("That is not a valid number. Please enter a whole number: ");
            }
        }

        int totalAvailable = questions.length;

        // If the user asks for more questions than are available,
        // limit the quiz to the number of questions we actually have.
        if (requestedQuestions > totalAvailable) {
            System.out.println();
            System.out.println("We only have " + totalAvailable + " questions available.");
            System.out.println("The quiz will use " + totalAvailable + " questions.");
            requestedQuestions = totalAvailable;
        }

        int correctCount = 0;
        int wrongCount = 0;

        System.out.println();
        System.out.println("Starting the quiz now, " + name + "!");
        System.out.println();

        // Ask each question in order, up to the requested number of questions.
        for (int i = 0; i < requestedQuestions; i++) {
            System.out.println("Question " + (i + 1) + ": " + questions[i]);
            System.out.print("Your answer: ");

            String userAnswer = input.nextLine();
            String correctAnswer = answers[i];

            // Normalize answers to ignore extra spaces and case differences.
            String trimmedUser = userAnswer.trim().toLowerCase();
            String trimmedCorrect = correctAnswer.trim().toLowerCase();

            if (trimmedUser.equals(trimmedCorrect)) {
                System.out.println("Correct!");
                correctCount++;
            } else {
                System.out.println("Incorrect.");
                System.out.println("The correct answer is: " + correctAnswer);
                wrongCount++;
            }

            System.out.println();
        }

        int totalAnswered = correctCount + wrongCount;

        double scorePercent = 0.0;
        if (totalAnswered > 0) {
            scorePercent = (double) correctCount / totalAnswered * 100.0;
        }

        System.out.println("Quiz Summary for " + name + ":");
        System.out.println("Total questions answered: " + totalAnswered);
        System.out.println("Number of correct answers: " + correctCount);
        System.out.println("Number of incorrect answers: " + wrongCount);
        System.out.printf("Final score: %.2f%%\n", scorePercent);

        // Close the Scanner to free the resource.
        input.close();
    }
}

