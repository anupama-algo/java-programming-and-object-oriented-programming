import java.util.Scanner;

class Session {

    String topic;
    int duration;
    String trainer;
    String room;


    Session(String topic, int duration, String trainer, String room) {

        this.topic = topic;
        this.duration = duration;
        this.trainer = trainer;
        this.room = room;

    }


    Session(String topic, int duration) {

        this(topic, duration, "Not Assigned", "Not Assigned");

    }


    Session(String topic) {

        this(topic, 0, "Not Assigned", "Not Assigned");

    }


    void displaySession() {

        System.out.println("SESSION DETAILS");
        System.out.println("Topic: " + topic);
        System.out.println("Duration: " + duration + " hours");
        System.out.println("Trainer: " + trainer);
        System.out.println("Room: " + room);

    }

}


public class TrainerSessionPlanner {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.print("Topic: ");
        String topic = sc.nextLine();


        System.out.print("Duration: ");
        int duration = sc.nextInt();


        while (duration <= 0) {

            System.out.print("Enter valid duration: ");
            duration = sc.nextInt();

        }


        sc.nextLine();


        System.out.print("Trainer: ");
        String trainer = sc.nextLine();


        System.out.print("Room: ");
        String room = sc.nextLine();


        Session session = new Session(
                topic,
                duration,
                trainer,
                room
        );


        session.displaySession();


        sc.close();

    }
}