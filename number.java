import java.util.Random;
import java.util.Scanner;

class Game{
    
    private int number ;  // random no to guess
    private int userInput; // user input number
    private int noOfGuesses; // number of attempts
    public Game(){
       Random rand = new Random();
        number = rand.nextInt(100) + 1;
    }
    public void takeUserInput(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Guess the number between 1 to 100 : ");
        userInput = sc.nextInt();
    }
    public boolean isCorrectNumber(){
        noOfGuesses++;
        if(userInput == number){
            System.out.print("Correct Guess you WON !! ");
            return true;
        }
        else if(userInput < number){
            System.out.println("Too LOW  increase number ...");
        }
        else{
            System.out.println("Too HIGH reduce number .....");
        }
        return false;
    }
    public int getnoOfGuesses(){
        return noOfGuesses;
    }
    public void setNoOfGuesses(int noOfGuesses){
        this.noOfGuesses = noOfGuesses;
    }



 }
public class number {
    public static void main(String[] args) {
      
        Game obj = new Game();
        boolean correct = false;
        while (!correct) {
            obj.takeUserInput();
            correct = obj.isCorrectNumber();
        }
        System.out.println();
        System.out.print("Total you guess :  "+ obj.getnoOfGuesses());
      

    }
}
