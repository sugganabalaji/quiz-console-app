public class QuestionService {

    Question[] questions = new Question[5];

    public QuestionService() {
        questions[0] = new Question(1, "What is the capital of France?", "A. Paris", "B. London", "C. Rome", "D. Berlin", "A");
        questions[1] = new Question(2, "What is the largest planet in our solar system?", "A. Earth", "B. Jupiter", "C. Saturn", "D. Mars", "B");
        questions[2] = new Question(3, "Who wrote 'To Kill a Mockingbird'?", "A. Harper Lee", "B. J.K. Rowling", "C. Ernest Hemingway", "D. Mark Twain", "A");
        questions[3] = new Question(4, "What is the chemical symbol for water?", "A. H2O", "B. CO2", "C. O2", "D. NaCl", "A");
        questions[4] = new Question(5, "Who painted the Mona Lisa?", "A. Vincent van Gogh", "B. Pablo Picasso", "C. Leonardo da Vinci", "D. Michelangelo", "C");
    }

    public Question[] playQuiz() {
        return questions;
    }

    public void printScore(String[] selections) {
        int score = 0;
        for (int i =0; i < questions.length; i++) {
            Question q = questions[i];
            String answer = q.getAnswer();

            String userAnswer = selections[i];

            if (answer.equalsIgnoreCase(userAnswer)) {
                score++;
            }
        }
        System.out.println("Your score is: " + score + "/" + questions.length);
    }
}
