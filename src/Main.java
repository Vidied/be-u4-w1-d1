import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Quale esercizio vuoi eseguire? (1, 2, 3):");
        int scelta = scanner.nextInt();
        scanner.nextLine();

        switch (scelta) {
            case 1:
                eseguiEsercizio1(scanner);
                break;
            case 2:
                eseguiEsercizio2(scanner);
                break;
            case 3:
                eseguiEsercizio3(scanner);
                break;
            default:
                System.out.println("Scelta non valida.");
        }

        scanner.close();
    }

    public static void eseguiEsercizio1(Scanner scanner) {
        System.out.println("ESERCIZIO #1");
        System.out.println("Scrivi il primo numero da moltiplicare");
        int primoNumero = scanner.nextInt();
        System.out.println("Scrivi il secondo numero per la moltiplicazione");
        int secondoNumero = scanner.nextInt();
        scanner.nextLine();

        double prodotto = moltiplica(primoNumero, secondoNumero);
        System.out.println("Il prodotto di " + primoNumero + " * " + secondoNumero + " è: " + prodotto);

        String concat = concatena("Anni: ", 25);
        System.out.println("Concatenazione: " + concat);

        String[] array5 = {"A", "B", "D", "E", "F"};
        System.out.println("Array originale: " + Arrays.toString(array5));
        String[] array6 = inserisciInArray(array5, "C");
        System.out.println("Array finale:    " + Arrays.toString(array6));
    }

    public static void eseguiEsercizio2(Scanner scanner) {
        System.out.println("ESERCIZIO #2");
        System.out.println("Inserisci la prima stringa:");
        String s1 = scanner.nextLine();
        System.out.println("Inserisci la seconda stringa:");
        String s2 = scanner.nextLine();
        System.out.println("Inserisci la terza stringa:");
        String s3 = scanner.nextLine();

        System.out.println("\nOrdine diretto: " + s1 + " " + s2 + " " + s3);
        System.out.println("Ordine inverso: " + s3 + " " + s2 + " " + s1);
    }

    public static void eseguiEsercizio3(Scanner scanner) {
        System.out.println("ESERCIZIO #3");
        System.out.print("Rettangolo - Inserisci lato A: ");
        double l1 = scanner.nextDouble();
        System.out.print("Rettangolo - Inserisci lato B: ");
        double l2 = scanner.nextDouble();
        System.out.println("Perimetro Rettangolo: " + perimetroRettangolo(l1, l2));

        System.out.print("\nInserisci un intero da verificare: ");
        int num = scanner.nextInt();
        System.out.println("Pari(0) o Dispari(1): " + pariDispari(num));

        System.out.print("\nTriangolo - Inserisci Lato 1: ");
        double t1 = scanner.nextDouble();
        System.out.print("Triangolo - Inserisci Lato 2: ");
        double t2 = scanner.nextDouble();
        System.out.print("Triangolo - Inserisci Lato 3: ");
        double t3 = scanner.nextDouble();
        System.out.println("Area Triangolo (Erone): " + perimetroTriangolo(t1, t2, t3));
    }

    public static int moltiplica(int a, int b) {
        return a * b;
    }

    public static String concatena(String testo, int numero) {
        return testo + numero;
    }

    public static String[] inserisciInArray(String[] arrayCinque, String nuovaStringa) {
        String[] arraySei = new String[6];
        arraySei[0] = arrayCinque[0];
        arraySei[1] = arrayCinque[1];
        arraySei[2] = nuovaStringa;
        arraySei[3] = arrayCinque[2];
        arraySei[4] = arrayCinque[3];
        arraySei[5] = arrayCinque[4];
        return arraySei;
    }

    public static double perimetroRettangolo(double latoA, double latoB) {
        return (latoA + latoB) * 2;
    }

    public static int pariDispari(int numero) {
        return numero % 2 == 0 ? 0 : 1;
    }

    public static double perimetroTriangolo(double a, double b, double c) {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}