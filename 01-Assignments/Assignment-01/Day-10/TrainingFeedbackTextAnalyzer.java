import java.util.Scanner;

class TrainingFeedbackTextAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String feedback;

        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;
        int symbols = 0;


        System.out.print("Feedback: ");
        feedback = sc.nextLine();


        feedback = feedback.toLowerCase();


        for (int i = 0; i < feedback.length(); i++) {

            char ch = feedback.charAt(i);


            if (ch == 'a' || ch == 'e' || ch == 'i' || 
                ch == 'o' || ch == 'u') {

                vowels++;

            } else if (Character.isLetter(ch)) {

                consonants++;

            } else if (Character.isDigit(ch)) {

                digits++;

            } else if (ch == ' ') {

                spaces++;

            } else {

                symbols++;
            }
        }


        System.out.println("TEXT ANALYSIS");
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces);
        System.out.println("Other Symbols: " + symbols);


        sc.close();
    }
}