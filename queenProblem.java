import java.util.Scanner;

public class queenProblem {
    public static boolean isCollision(int[] q, int r){
            for(int i=0;i<r;i++){
                if(q[i] == q[r]) return false;
                if(q[i] + i == q[r] + r) return false;
                if(q[i] - i == q[r] - r) return false;
            }
            return true;
        
    }
    public static boolean enumerate(int[] q, int n) {
        if (n == 0) {
            printQueens(q);
            return true; 
        }
        int L = q.length;
        int r = L - n;
        for (int i = 0; i < L; i++) {
            q[r] = i;
            if (!isCollision(q, r)) continue;
            
            if (enumerate(q, n - 1)) {
                return true;
            }
        }
        return false; 
    }
    public static void printQueens(int[] q){
        int L = q.length;
        for(int r=0; r<L;r++){
            for(int c=0;c<L;c++){
                if(q[r]==c){
                    System.out.print(" Q ");
                }
                else{
                    System.out.print(" * ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner scanSize = new Scanner(System.in);
        int N = scanSize.nextInt();
        int[] q = new int[N];
        enumerate(q, N);
    }
}
