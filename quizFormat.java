import java.util.Scanner;

public class quizFormat{
     public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        String[] answers = {"c", "c", "b"};
        String[] responses = {"", "", ""};

       System.out.println("What is 2 + 2?");
       System.out.println("a) 2");
       System.out.println("b) 3");
       System.out.println("c) 4");
       System.out.println("d) 5");
       System.out.println("                ");
       System.out.println("Your answer:");
       responses[0] = scan.next();
       System.out.println("---------------");

       System.out.println("What is the capital of Canada");
       System.out.println("a) Montreal");
       System.out.println("b) Toronto");
       System.out.println("c) Ottawa");
       System.out.println("d) Ontario");
       System.out.println("                ");
       System.out.println("Your answer:");
       responses[1] = scan.next();
       System.out.println("---------------");

       System.out.println("What is the fastest land animal?");
       System.out.println("a) Tiger");
       System.out.println("b) Cheetah");
       System.out.println("c) Giraffe");
       System.out.println("d) Wolf");
       System.out.println("                ");
       System.out.println("Your answer:");
       responses[2] = scan.next();
       System.out.println("---------------");

      

        int score = 0;

        for(int i = 0; i < 3; i++) {
            if(responses[i].equalsIgnoreCase(answers[i])) {
                score++;
            }
        }
      
       System.out.println("Congrats. Your score is: " + score + "/3");

        }

    }