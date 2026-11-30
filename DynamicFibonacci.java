import java.util.Scanner;
public class DynamicFibonacci {
    public static long saveFibonacci(int n){
        long[] value=new long[n+1];
        boolean[] computed = new boolean[n+1];
        computed[0] = true; value[0] = 0;
        computed[1] = true; value[1] = 1;
        return fibonacci(n, value, computed);
    }
    public static long fibonacci(int n, long[]value, boolean[] computed){
        if(computed[n]) return value[n];
        value[n] = fibonacci(n-1, value,computed) + fibonacci(n-2, value, computed);
        computed[n]=true;
        return value[n];
    }
    public static void main(String[] args) {
        Scanner scanFibonacci = new Scanner(System.in);
        int x = scanFibonacci.nextInt();        
        System.out.println("Fibonacci number on " + x + ". position is " + saveFibonacci(x));
    }
}
