import java.util.Scanner;
public class CouponCollector {
    public static int collect(int N){
        int distinct = 0, total=0;
        boolean[] found = new boolean[N];
        while(distinct<N){
            int r = (int)(Math.random() * N);
            if (!found[r]) distinct++;
            found[r]=true;
            total++;
        }
        return total;
    }
    public static void main(String[] args) {
        Scanner scanCards = new Scanner(System.in);
        int numOfCards = scanCards.nextInt();
        int sumOfResuts = 0;
        for(int i=0;i<10000;i++){
            sumOfResuts+=collect(numOfCards);
        }
        double averageResult = (double)sumOfResuts/10000;
        double rounded = Math.round(averageResult * 100.0) / 100.0;
        System.out.println("On average you need: "+ rounded + " cards");
    }
}
