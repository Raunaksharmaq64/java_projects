
import java.util.Scanner;
import java.util.UUID;


public class monkeyTyping {



    static String randomWords(){

        String word = UUID.randomUUID()
                .toString()
                .replaceAll("[^a-zA-Z]", "")
                .substring(0, 8)
                .toLowerCase();



        System.out.println("Type this word :- " + word);
        return word;


    }





    static void MainLogic() {
        String wordsRandom = randomWords();

        long startTime = System.currentTimeMillis();


        int count = 0;
        int correctWord=0;
        Scanner sc = new Scanner(System.in);
        String userEntry = "";

        while (true) {

            userEntry = sc.next();

            if ("stop".equals(userEntry)) {
                System.out.println("Game over ! you quite");
                System.out.println();
                break;
            }

            if (userEntry.equals(wordsRandom)) {
                count++;
                correctWord++;
                System.out.println("Good ! carry on ... ");
                System.out.println();
                wordsRandom=randomWords();
            } else {
                count--;
                System.out.println("wrong entry .... ");
                System.out.println();
                wordsRandom=randomWords();
            }


        }

        long endTime = System.currentTimeMillis();
        long timeTakenSec = (endTime - startTime) / 1000;



                System.out.println("Your score = " + count);
                System.out.println("Time taken = " + timeTakenSec + " seconds");

                long wpm;

        if (timeTakenSec > 0) {
            wpm = (correctWord * 60) / timeTakenSec;
        } else {
            wpm = 0;
        }


                System.out.println("your rate of words per minutes :- "+ wpm);





    }




    public static void main(String[] args) {

        MainLogic();

    }
}
