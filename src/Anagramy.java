import java.util.Scanner;

public class Anagramy {
    public static void main(String[] args) {
        String napis1 = wczytajNapis("Podaj pierwszy napis");

        String napis2 = wczytajNapis("Podaj drugi napis");

        if(czyAnagramy(napis1, napis2))
            System.out.printf("Napisy %s, %s, %s są anagramami", napis1, napis2);
        else
            System.out.printf("NNapisy %s, %s, %s nie są anagramami", napis1, napis2);
    }


    private static String wczytajNapis(String s) {
        System.out.printf("%s", s);
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }

    private static boolean czyAnagramy(String napis1, String napis2) {
        if(napis1.length() == napis2.length())
            return false;
        else {
            String napis1Sort = sortuj(napis1);
            String napis2Sort = sortuj(napis2);
            if(napis1Sort.equals(napis1Sort))
                return true;
            else return false;
        }
    }

    private static String sortuj(String napis) {
        char[] znaki = napis.toCharArray();
        boolean posortowane = false;
        while (!posortowane){
            posortowane = true;
            for (int i = 0; i < znaki.length -1; i++) {
                char pom = znaki[i];
                znaki[i] = znaki[i+1];
                znaki[i+1] = pom;
                posortowane = false;
            }
        }
        String wynik = new String(znaki);
        return wynik;
    }

}
