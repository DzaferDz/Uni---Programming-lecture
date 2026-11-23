public class BoardingSimulator {
    public static void main(String[] args) {
        int anzahlFleuge=Integer.parseInt(args[0]);
        int gekommen=0, anzahlPassagiere=0, ueberbuchung=0;
        for(int i=0;i<anzahlFleuge; i++){
            for(int j=0;j<78;j++){
                if(Math.random()<0.92){
                    gekommen++;
                    anzahlPassagiere++;
                }
                if(gekommen>75){
                    ueberbuchung++;    
                    j=78;
                }
            }
            gekommen=0;
        }
        System.out.println("Überbuchungen: "+ueberbuchung + "(" + (double)ueberbuchung/anzahlFleuge*100 + "%)");
        System.out.println("Mittelwert: "+ (double)anzahlPassagiere/anzahlFleuge);
    }
}
