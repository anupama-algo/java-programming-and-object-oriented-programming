import java.util.Scanner;

class QuizResponseEvaluation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char[] answerKey = new char[10];
        char[] responses = new char[10];

        int correct = 0;
        int incorrect = 0;
        int unattempted = 0;


        System.out.print("Answer key: ");

        for (int i = 0; i < 10; i++) {

            answerKey[i] = sc.next().charAt(0);

        }


        System.out.print("Student responses: ");

        for (int i = 0; i < 10; i++) {

            responses[i] = sc.next().charAt(0);

            while (responses[i] != 'A' &&
                   responses[i] != 'B' &&
                   responses[i] != 'C' &&
                   responses[i] != 'D' &&
                   responses[i] != 'X') {

                System.out.print("Enter A, B, C, D or X: ");
                responses[i] = sc.next().charAt(0);
            }
        }


        for (int i = 0; i < 10; i++) {

            if (responses[i] == 'X') {

                unattempted++;

            } else if (responses[i] == answerKey[i]) {

                correct++;

            } else {

                incorrect++;

            }
        }


        System.out.println("QUIZ RESULT");
        System.out.println("Correct Answers: " + correct);
        System.out.println("Incorrect Answers: " + incorrect);
        System.out.println("Unattempted: " + unattempted);


        sc.close();
    }
}