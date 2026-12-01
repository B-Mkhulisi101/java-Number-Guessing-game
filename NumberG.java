import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

class Number{
public int guess;
public String choice;
public int score = 0;
public int randomNum ;
Scanner scanner = new Scanner(System.in);

public void guessNumber(int num){

do {

    System.out.println("----------Guess the number-------");
    System.out.println("i. Start Game ");
   System.out.println("ii. Exit ");
    
    choice = this.scanner.next();

    switch(choice){

        case "i":
            
            System.out.println("insert a number between 1 and 1000");
            guess = this.scanner.nextInt();
           
                
                while (guess != randomNum){
                if (randomNum < guess){
                    System.out.println("Your guess is too high! try again");
                    guess = this.scanner.nextInt();
                }
                else if (randomNum > guess){
                        System.out.println("your guess is too low! try again");
                        guess = this.scanner.nextInt();
                    }
                    
                }
                score++;
                System.out.println("Correct! well Done!! score: " + score);
              
            break;

        case "ii":
            score = 0;
            System.out.print("Goodbye! ^-^");
            return;
    }     


}while(true);


}


}


 public class NumberG{

public static void main(String[] Args){

    
Number obj = new Number();
obj.randomNum = ThreadLocalRandom.current().nextInt(1000);
obj.guessNumber(obj.randomNum);

}
 }

