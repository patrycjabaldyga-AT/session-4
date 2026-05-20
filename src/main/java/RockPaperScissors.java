import java.util.ArrayList;
import java.util.HashMap;

public class RockPaperScissors {
    public static void main() {
        int human;
        computerFunction(3);
    }

    // computer need to choose random, but player/human is hardcoded.
    public static void computerFunction(int human) {
        int min = 1;
        int max = 3;
        int range = max - min + 1;

        int computer = (int) (Math.random() * range) + min;
//        System.out.println(computer);

        HashMap<Integer, String> gestures = new HashMap<>();
        gestures.put(1, "Rock");
        gestures.put(2, "Paper");
        gestures.put(3, "Scissors");


        if (computer == human) {
            System.out.println("It's a Tie!");
        } else if (computer == 1 && human == 2) {
            System.out.println("Human wins. Human chose " + gestures.get(2) + " and computer got " + gestures.get(1) + ".");
        } else if (computer == 1 && human == 3) {
            System.out.println("Computer wins. Computer choose " + gestures.get(1) + " and human got " + gestures.get(3) + ".");
        } else if (computer == 2 && human == 3) {
            System.out.println("Human wins! Human choose " + gestures.get(3) + " and computer got " + gestures.get(2) + ".");
        } else if (computer == 2 && human == 1) {
            System.out.println("Computer wins. Computer choose " + gestures.get(2) + " and human got " + gestures.get(1) + ".");
        } else if (computer == 3 && human == 2) {
            System.out.println("Computer wins. Computer choose " + gestures.get(3) + " and human got " + gestures.get(2) + ".");
        } else if (computer == 3 && human == 1) {
            System.out.println("Human wins! Human choose " + gestures.get(1) + " and computer got " + gestures.get(3) + ".");
        } else {
            System.out.println("Something didn't work!");
        }
    }
}
