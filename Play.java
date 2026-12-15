import java.util.Scanner;

public class Play {
    private String player1;
    private String player2;

    public void start(){
        names();          //user enter names
        playGame();       //run the game

        while(true){
            Scanner input = new Scanner(System.in);
            System.out.print("Would you like to play again? ");
            char again = input.next().charAt(0);
            again = Character.toUpperCase(again);

            if (again == 'N') {
              System.out.println("---- Hasta La Vista Baby ----");
             break;
            }else if (again == 'Y'){
                System.out.println();
                start();
                break;
            } else {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        }
    }

    //prompt user to enter their names
    public void names(){
        Scanner nameInput = new Scanner(System.in);

        System.out.printf("Enter the first player's name: ");
        player1 = nameInput.nextLine();

        System.out.printf("Enter the second player's name: ");
        player2 = nameInput.nextLine();

        System.out.println();
    }

    //main game loop, stop when one player wins
    public void playGame(){
        int score1 = 0;
        int score2 = 0;
        int countTurn = 1; 
        
        while(true){
            printScores(score1,score2);  //print current scores

            //print which turn is playing
            System.out.printf("Turn " + "%d\n", countTurn);
            System.out.println("------");

            //update the score
            score1 += playerPoint(player1);   
            score2 += playerPoint(player2);

            countTurn++;

            //winning condition
            if(score1 > 1000 && score2 > 1000){
                if(score1 == score2) break;
                else if(score1 > score2){
                    printScores(score1,score2);
                    System.out.printf("%s Wins!\n", player1);
                    System.out.println();
                    break;
                }else{
                    printScores(score1,score2);
                    System.out.printf("%s Wins!\n", player2);
                    System.out.println();
                    break;
                }

            }else if(score1 > 1000){
                printScores(score1,score2);
                System.out.printf("%s Wins!\n", player1);
                System.out.println();
                break;
            } else if(score2 > 1000){
                printScores(score1,score2);
                System.out.printf("%s Wins!\n", player2);
                System.out.println();
                break;
            }
        }
    }

    //print current score
    private void printScores(int score1, int score2) {
        System.out.println("The scores are:");
        System.out.printf("       %-10s %-15d\n",player1 + ":",score1);
        System.out.printf("       %-10s %-15d\n",player2 + ":",score2);
        System.out.println();
    }

    //calculate one player's point
    private int playerPoint(String playerName){
        int shakes = getShakes(playerName);       //ask player how many shakes

        int[] roll = getRoll(shakes);             //roll the dice

        Calculator calulate = new Calculator();   //calculate the points
        int points = calulate.calculateScore(roll);

        System.out.printf("       %s earns %d points\n",playerName ,points);
        System.out.println();

        return points;  // return the points
    }

    //ask player how many shakes
    private int getShakes(String playerName){
        Scanner input = new Scanner(System.in);
        int shakes;

        while(true){
            System.out.printf("       How many times would %s like to shake the dice? ", playerName);
            shakes = input.nextInt();
            if(shakes < 1 || shakes > 1000)
                System.out.println("       The number should be between 1 and 1000.");
            else break;
        }
        return shakes;
    }

    //roll the dice
    private int[] getRoll(int shakes){
        RollSimulator roll = new RollSimulator();
        int[] dice = roll.dice(shakes);
        System.out.print("       The roll is: ");
        for(int i = 0; i < 6; i++){
            System.out.print(dice[i]+" ");
        }
        System.out.println();

        return dice;
    }

}
