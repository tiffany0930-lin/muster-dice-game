public class Calculator {

    public static int calculateScore(int[] dice){
        int[] count = new int[6];
        for (int i = 0; i < dice.length; i++) {
            for(int j = 0; j < count.length; j++) {
                if((dice[i]-1) == j){
                    count[j]++;
                }
            }
        }
        int finalPoint = pointsRule(count);
        return finalPoint;
    }

    public static int pointsRule(int[] count){
        int finalPoint = 0;
        int straightCount = 0;
        int pairCount = 0;

        if(count[2] == 1 || count[2] == 2) finalPoint = 3;   // Check for 3

        if(count[4] == 1 || count[4] == 2) finalPoint = 5;    // Check for 5
        
        for (int i = 0; i < count.length; i++) {
            if(count[i] == 1) straightCount++;                           // Check for straight:
            
            if(count[i] % 2 == 0) pairCount += count[i] / 2;             // Check for 3 pairs
 
            if(count[i] >= 3 && count[i] <= 5) finalPoint = (i+1) *10;   // Check for three-of-a-kind
        }
        
        if(straightCount == 6) finalPoint = 300; 

        if(pairCount == 3) finalPoint = 150;

        return finalPoint;
    }
}
