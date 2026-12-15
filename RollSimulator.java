import java.util.Random;

public class RollSimulator {

    public static Random rnd = new Random();

    public static int[] dice(int shakes){
        int[] diceShakes = new int[6];

        for(int i = 0; i < shakes;i++){
            for(int j = 0; j < 6; j++) {
                diceShakes[j] = rnd.nextInt(6)+1;
            }
        }
        return diceShakes;
    }
}
