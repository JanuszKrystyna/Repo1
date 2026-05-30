import java.util.Scanner;

/**
 * Główna klasa uruchomieniowa
 * Program do sprawdzania czy 2 napisy są anagramami
 */

public class Anagramy {
    /**
     * Główna funkcja uruchomianiowa
     *
     * @param args - nieużywane
     */
    public static void main(String[] args) {
        //Program na zaliczenie
        System.out.printf("Program sprawdzający czy 2 napisy są anagramami");
        //wczytanie napisów
        String napis1 = wczytajNapis("Podaj pierwszy napis");

        String napis2 = wczytajNapis("Podaj drugi napis");


        if (czyAnagramy(napis1, napis2))
            System.out.printf("Napisy %s, %s, %s są anagramami", napis1, napis2);
        else
            System.out.printf("Napisy %s, %s, %s nie są anagramami", napis1, napis2);
    }

    /**
     * Metoda do wczytywania napisu
     * @param s - zachęta do wprowadzenia napisu
     * @return - zwraca wprowadzone napisy
     */
    private static String wczytajNapis(String s) {
        System.out.printf("%s", s);
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }


    /**
     * Metoda sprawdzająca czy napis1 i napis2 są anaggramami
     *
     * @param napis1 - pierwszy napis
     * @param napis2 - drugi napis
     * @return - true gdy napis1 i napis2 są anagramami, w przeciwnym wypadku false
     */
    private static boolean czyAnagramy(String napis1, String napis2) {
//        sprawdza czy długość napisów jest jednakowa
        if (napis1.length() == napis2.length())
            return false;
        else {
//            sortuje litery w napis1 i napis2
            String napis1Sort = sortuj(napis1);
            String napis2Sort = sortuj(napis2);
//            porównuje posortowane napisy
            if (napis1Sort.equals(napis1Sort))
                return true; //jeżeli posortowane napisy są równe to napis1 i napis2 są anagramami
            else return false; //jeżeli nie, to nie są anagramami
        }
    }


    /**
     * Metoda sortująca litery w napisie
     *
     * @param napis - napis którego litery będą sortowane
     * @return - napis z alfabetycznie posortowanymi literami
     */
    private static String sortuj(String napis) {
//        zmiana napis na tablicę
        char[] znaki = napis.toCharArray();
        boolean posortowane = false;
//        jeśli była zamiana znaków, to tablica nie jest posortowana
        while (!posortowane) {
            posortowane = true; //tablica jest posortowana - wartość wyjściowa
//            sprawdzenie znaków do przedostatniego
            for (int i = 0; i < znaki.length - 1; i++) {
//                jeżeli znak i jest wiekszy od kolejnego to zamienia ich pozycje
                char pom = znaki[i];
                znaki[i] = znaki[i + 1];
                znaki[i + 1] = pom;
                posortowane = false; //jeżeli była zamiana to tablica nie jest posortowana
            }
        }

//        zamiana tablicy na String
        String wynik = new String(znaki);
        return wynik;
    }
}
