import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InitialChart chart = new InitialChart();   //display the patterns
        Play game = new Play();                    //main game logic

        chart.printChart();
        ask(game);            //ask user if they want to play
    }

    //ask user if they want to play
    public static void ask(Play game){
        if(askPlay()){
            System.out.println();
            game.start();              //if choose yes, start the game
        } else {
            System.out.println("---- Hasta La Vista Baby ----");
        }
    }

    //user answer y or n
    public static boolean askPlay() {
        while(true){
            System.out.printf("Would you like to play (Y/N)? ");
            Scanner input = new Scanner(System.in);

            char choice = input.next().charAt(0);
            choice = Character.toUpperCase(choice);

            if(choice == 'Y') return true;
            else if(choice == 'N') return false;
            else System.out.println("Invalid input. Please enter Y or N.");
        }
    }
}
