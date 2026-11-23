public class Looping {
    private static long reverse(long n) {
        long umgekehreteZahl = 0;
        while (n > 0) {
            long letzteZahl = n % 10;
            umgekehreteZahl = umgekehreteZahl * 10 + letzteZahl;
            n /= 10;
        }
        return umgekehreteZahl;
    }

    private static boolean isPalindrome(long n) {
        return n == reverse(n);
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Bitte geben Sie die Obergrenze als Parameter an.");
            return;
        }
        long obergrenze = Long.parseLong(args[0]);
        if (obergrenze <= 0) {
            System.out.println("Bitte geben Sie eine positive Obergrenze als Parameter an.");
            return;
        }
        long n = 1, s, r, k;
        boolean Kandidat;
        while (n <= obergrenze) {
            k = n;
            Kandidat = false; 
            while (true) {
                r = reverse(k);
                if (k > Long.MAX_VALUE - r) {
                    Kandidat = true;
                    break;
                }
                s = k + r;
                if (isPalindrome(s)) {
                    Kandidat = false;
                    break;
                }
                k = s;
            }
            if (Kandidat) {
                System.out.println(n);
            }
            n++;
        }
    }
}