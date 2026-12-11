import java.util.Scanner;

class Oblig7 {
    private static Labyrint lab;
    public static void main(String[] args) {
        try {
            lagLabyrintFraArgs(args);
        } catch(IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
        
        beOmBrukerInput();
    }

    private static void beOmBrukerInput() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Skriv inn koordinatene <rad> <kolonne> til ruta du vil finne aapning fra (-1 for aa avslutte):");
        while(sc.hasNextLine()) {
            String nesteInput = sc.nextLine();
            if(nesteInput.equals("-1")) break;
            String[] nesteInputArr = nesteInput.split(" ");
            int radInput = 0, kolInput = 0;
            try {
                radInput = Integer.parseInt(nesteInputArr[0]);
                kolInput = Integer.parseInt(nesteInputArr[1]);
            } catch(NumberFormatException numberException) {
                System.out.println("Du kan kun skrive inn tall (2 stk.) med mellomrom mellom. Proev igjen: ");
                continue;
            } catch(ArrayIndexOutOfBoundsException indexException) {
                System.out.println("Du maa skrive inn <rad> <kolonne>. Husk mellomrom. Proev igjen: ");
                continue;
            }
            System.out.println("\nAapning(er): ");        
            lab.finnUtVeiFra(radInput, kolInput);
            lab.printKortesteUtvei();
            System.out.println("\nSkriv inn koordinatene <rad> <kolonne> til ruta du vil finne aapning fra (-1 for aa avslutte):");
        }
        sc.close();
    }
    
    private static void lagLabyrintFraArgs(String[] args) throws IllegalArgumentException {
        if(args.length == 1) {
            lab = new Labyrint(args[0]);
        } else if(args.length == 0) {
            throw new IllegalArgumentException(
                "\n[ERROR] Du maa sende med filnavn som argument til programmet." +
                "\n[EXPECTED FORMAT] java Oblig7 <filnavn>\n"
            );
        } else {
            throw new IllegalArgumentException(
                "\n[ERROR] Du kan ikke sende med flere enn ett argument/filnavn til programmet." +
                "\n[EXPECTED FORMAT] java Oblig7 <filnavn>\n"
            );
        }
    }
}
