import java.util.Scanner;

class TrainingFeedbackSummary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String studentName;
        int contentRating;
        int explanationRating;
        int practicalRating;

        int totalRating;
        double averageRating;

        System.out.print("Student name: ");
        studentName = sc.nextLine();

        System.out.print("Content rating: ");
        contentRating = sc.nextInt();

        System.out.print("Explanation rating: ");
        explanationRating = sc.nextInt();

        System.out.print("Practical rating: ");
        practicalRating = sc.nextInt();

        if (contentRating >= 1 && contentRating <= 5 &&
            explanationRating >= 1 && explanationRating <= 5 &&
            practicalRating >= 1 && practicalRating <= 5) {

            totalRating = contentRating + explanationRating + practicalRating;
            averageRating = totalRating / 3.0;

            System.out.println("TRAINING FEEDBACK");
            System.out.println("Content: " + contentRating + "/5");
            System.out.println("Explanation: " + explanationRating + "/5");
            System.out.println("Practical Work: " + practicalRating + "/5");
            System.out.printf("Average Rating: %.2f/5%n", averageRating);

        } else {
            System.out.println("Invalid rating. Enter values between 1 and 5.");
        }

        sc.close();
    }
}