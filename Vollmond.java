public class Vollmond{
    public static void main (String[] args){
        int n = Integer.parseInt(args[0]);
        int jahr = 2026;
        String[] monate = {"Januar", "Februar", "Maerz", "April", "Mai", "Juni", "Juli", "August", "September", "Oktobar", "November", "Dezember"};
        int[] tageProMonat = {31,28,31,30,31,30,31,31,30,31,30,31};
        int i=0,tag=1, k=0,Vollmond=1;
        while(i<n){
            tag+=29;
            Vollmond++;
            int tageProMonatJetzt=tageProMonat[k];
            if((jahr%4==0 && jahr%100 !=0)||jahr%400==0){
                tageProMonat[1]=29;
            }
            if(tag>tageProMonat[k]){
                k++;
                Vollmond=1;
                tag-=tageProMonatJetzt;
            }
            if(k==12){
                k=0;
                jahr++;
            }
            String monatJetzt=monate[k];
            if(Vollmond==2){
                System.out.println(jahr + ", " + monatJetzt);
                i++;
            }
        }
    }
}