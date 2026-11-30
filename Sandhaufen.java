public class Sandhaufen {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Fehler: Bitte genau zwei Argumente angeben (Koerner und Groesse).");
            return; 
        }
        int koerner = Integer.parseInt(args[0]);
        int groesse = Integer.parseInt(args[1]);
        int[][] sandHaufen = new int[groesse][groesse];
        sandHaufen[groesse/2][groesse/2] = koerner;

        int anzahlKippung = 0;
        boolean kippung = true;
        while(kippung==true)  {
            kippung=false;
            for(int i = 0; i<groesse;i++){
                for(int j=0;j<groesse; j++){
                    int rest = sandHaufen[i][j] %4;
                    if(sandHaufen[i][j]>=4){
                        int quotient = sandHaufen[i][j]/4;
                        kippung = true;
                        sandHaufen[i][j]=rest;
                        anzahlKippung+=quotient;
                        if(i!= 0)sandHaufen[i-1][j] += quotient;
                        if(j!=0)sandHaufen[i][j-1] += quotient;
                        if(i!=groesse-1)sandHaufen[i+1][j] += quotient;
                        if(j!=groesse-1)sandHaufen[i][j+1] += quotient;
                    }
                } 
            }
        }
        for(int i=0;i<groesse;i++){
            for(int j=0;j<groesse;j++){
                if(sandHaufen[i][j] == 0) System.out.print(".");
                if(sandHaufen[i][j] == 1) System.out.print(":");
                if(sandHaufen[i][j] == 2) System.out.print("o");
                if(sandHaufen[i][j] == 3) System.out.print("#");
            }
            System.out.println();
        }
        System.out.println("Kippungen: " + anzahlKippung);
    }
}
