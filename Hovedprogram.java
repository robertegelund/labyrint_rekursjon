import java.util.Scanner;

class Hovedprogram {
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
        String nesteInput = sc.nextLine();
        while(!nesteInput.equals("-1")) {
            String[] nesteInputArr = nesteInput.split(" ");
            int radInput = 0, kolInput = 0;
            try {
                radInput = Integer.parseInt(nesteInputArr[0]);
                kolInput = Integer.parseInt(nesteInputArr[1]);
            } catch(NumberFormatException numberException) {
                if(nesteInput.length() != 0) {
                    System.out.println("Du skrev inn bokstav(er), men kan kun skrive inn tall. Proev igjen: ");
                }
                nesteInput = sc.nextLine(); continue;
            } catch(ArrayIndexOutOfBoundsException indexException) {
                System.out.println("Du maa skrive inn <rad> <kollone>. Husk mellomrom. Proev igjen: ");
                nesteInput = sc.nextLine(); continue;
            }
            System.out.println("\nAapning(er): ");        
            lab.finnUtVeiFra(radInput, kolInput);
            System.out.println(lab);
            lab.printKortesteUtvei();
            System.out.println("\nSkriv inn koordinatene <rad> <kolonne> til ruta du vil finne aapning fra (-1 for aa avslutte):");
            nesteInput = sc.nextLine();
        }
        sc.close();
    }
    
    private static void lagLabyrintFraArgs(String[] args) throws IllegalArgumentException {
        if(args.length == 1) {
            lab = new Labyrint(args[0]);
        } else if(args.length == 0) {
            throw new IllegalArgumentException(
                "\n[ERROR] Du maa sende med filnavn som argument til programmet." +
                "\n[EXPECTED FORMAT] java Hovedprogram <filnavn>\n"
            );
        } else {
            throw new IllegalArgumentException(
                "\n[ERROR] Du kan ikke sende med flere enn ett argument/filnavn til programmet." +
                "\n[EXPECTED FORMAT] java Hovedprogram <filnavn>\n"
            );
        }
    }
}
