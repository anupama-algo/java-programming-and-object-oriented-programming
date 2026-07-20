import java.util.Scanner;

class FitnessCalorieRecommendation {

    static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }

    static String getBMICategory(double bmi) {

        String category;

        if (bmi < 18.5) {
            category = "Underweight";
        } else if (bmi < 25) {
            category = "Normal";
        } else if (bmi < 30) {
            category = "Overweight";
        } else {
            category = "Obese";
        }

        return category;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double weight;
        double height;
        double bmi;
        String category;

        System.out.print("Weight in kg: ");
        weight = sc.nextDouble();

        System.out.print("Height in metres: ");
        height = sc.nextDouble();

        if (weight > 0 && height > 0) {

            bmi = calculateBMI(weight, height);

            category = getBMICategory(bmi);

            System.out.println("FITNESS REPORT");
            System.out.printf("BMI: %.2f\n", bmi);
            System.out.println("Category: " + category);
            System.out.println("Recommendation: Maintain regular exercise and balanced diet.");

        } else {
            System.out.println("Invalid input values.");
        }

        sc.close();
    }
}