import java.time.LocalTime;
import java.util.Random;
import java.util.Scanner;

public class TypingSpeed {

   static String[] words = {"hammer", "enevelope", "popsicle", "cantaloupe", 
                        "contemporary", "schedule", "microphone", 
                        "biscuit", "elephant", "bakery", "the", "dictionary",
                        "dragon", "hello", "a", "monster", "but", "on"};
    public static void main(String[] args) throws InterruptedException {

        System.out.println("3");
        Thread.sleep(1000);

        System.out.println("2");
        Thread.sleep(1000);

        System.out.println("1");
        Thread.sleep(1000);

        Random rand = new Random();
        for(int i = 0; i < 7; i++) {
            System.out.print(words[rand.nextInt(17)] + " ");  
        }
        System.out.println();
        double start = LocalTime.now().toNanoOfDay();

        Scanner scan = new Scanner(System.in);
        String typedWords = scan.nextLine();
        double end = LocalTime.now().toNanoOfDay();

        double elaspedTime = end - start;
        double seconds = elaspedTime / 1000000000.0;
        int numChars = typedWords.length();

        int wpm = (int) ((((double) numChars / 5) / seconds) * 60);

        System.out.println("Your words per minute is " + wpm + "/per minute!");

    }
}
