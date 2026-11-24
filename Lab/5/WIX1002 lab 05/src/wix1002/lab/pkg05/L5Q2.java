package wix1002.lab.pkg05;
import java.util.Random;
public class L5Q2 {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] numbers = new int[10];
        for (int i = 0; i < 10; i++) {
            int temp = rand.nextInt(21); // Generate a random number between 0 and 20
            boolean isDuplicate = false;
            for (int j = 0; j < i; j++) {
                if (numbers[j] == temp) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                numbers[i] = temp;
            } else {
                i--; // Try again
            }
        }
        for (int n : numbers) {
            System.out.print(n + " ");
        }
    }
}