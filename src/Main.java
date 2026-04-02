import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        QuestionService  questionService = new QuestionService();

        Question[] questions = questionService.playQuiz();

        String[] selection = new  String[questions.length];

        for (int i = 0; i < questions.length; i++) {
            Question q = questions[i];
            System.out.println("Question no: " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());

            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
        }

        System.out.println("Your selections are: ");
        for (String s : selection) {
            System.out.println(s);
        }

        questionService.printScore(selection);
    }
}