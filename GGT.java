public class GGT{
    public static void main(String[] args){
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        if(a<=0 || b<=0){
            System.out.println("Fehler: Bitte nur positive Zahlen als Argumente verwenden");
            System.exit(-1);
        }
        int m=a, n=b;
        
        while(n!=0){
            int temp = m;
            if(m<n){
                m=n;
                n=temp;
            }
            int r=m-n;
            m=n;
            n=r;
            if(n==0){
                System.out.println("ggT(" + a + ", "+ b + ") = "+ m);
            }
        }
    }
}