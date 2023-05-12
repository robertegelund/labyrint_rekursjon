import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class Labyrint {
    private int antRad, antKol;
    private Rute[][] ruter;
    private List<Aapning> aapninger = new ArrayList<>();

    Labyrint(String filnavn) {
        Scanner sc = lesFil(filnavn);
        lagRutearray(sc);
        lagLabyrint(sc);
        leggTilNaboer();
        System.out.println("\nSlik ser labyrinten ut:\n" + this);
    }

    public void finnUtVeiFra(int rad, int kol) {
        Rute rute = hentRute(rad, kol);
        if(rute != null) {
            rute.finn(null);
        } else {
            System.out.println("Du kan ikke starte i en rute som er utenfor labyrinten.");
        }
    }

    private Scanner lesFil(String filnavn) {
        Scanner sc = null;
        try {
            sc = new Scanner(new File(filnavn));
        } catch(FileNotFoundException e) {
            System.err.println(
                "\n[ERROR] Finner ikke filen. Vennligst sjekk filstien.\n" + 
                "Programmet avsluttes.\n"
            );
            System.exit(1);
        }
        return sc;
    }

    private void lagRutearray(Scanner sc) {
        antRad = sc.nextInt(); antKol = sc.nextInt();
        ruter = new Rute[antRad][antKol];
        //Hopper til neste linje
        sc.nextLine();
    }

    private String formaterRad(int radNr, Scanner sc) {
        //Sjekker om det finnes flere rader enn oppgitt i filen
        if(radNr >= antRad) {
            System.out.println(
                "\n[ERROR] Filen har flere rader enn oppgitt i filen. Programmet avsluttes.\n"
            );
            System.exit(1);
        }

        String rad = sc.nextLine();

        //Ignorerer blanke linjer
        while(rad.length() == 0) rad = sc.nextLine();

        //Sjekker om det finnes flere eller færre kolonner enn oppgitt i filen
        if(rad.length() > antKol || rad.length() < antKol) {
            System.out.println(
                "\n[ERROR] Det finnes et annet antall kolonner enn oppgitt i filen. " + 
                "Programmet avsluttes.\n"
            );
            System.exit(1);
        }
        
        //Ignorerer eventuelle mellomrom mellom tegnene
        rad = rad.replace(" ", "");

        return rad;
    }

    private void lagLabyrint(Scanner sc) {
        int radNr = 0;
        while(sc.hasNextLine()) {
            String rad = formaterRad(radNr, sc);
            leggTilRute(radNr, rad.split(""));
            radNr++;
        }
        sc.close();
    }

    private void leggTilRute(int rad, String[] radArr) {
        for(int kol = 0; kol < antKol; kol++) {
            boolean ruteErLangsKanten = false;
            if( (rad == 0) || (rad == antRad-1) || (kol == 0) || (kol == antKol-1) ) {
                ruteErLangsKanten = true;
            }
            if(radArr[kol].equals("#")) {
                ruter[rad][kol] = new SortRute(rad, kol, this);
            } else if(radArr[kol].equals(".") && ruteErLangsKanten) {
                Aapning aapning = new Aapning(rad, kol, this);
                ruter[rad][kol] = aapning;
                aapninger.add(aapning);
            } else if(radArr[kol].equals(".")) {
                ruter[rad][kol] = new HvitRute(rad, kol, this);
            } else {
                System.out.println(
                    "\n[ERROR] Det finnes andre tegn enn . og #. Programmet avsluttes.\n"
                );
                System.exit(1);
            }
        }
    }

    private void leggTilNaboer() {
        for(int rad = 0; rad < antRad; rad++) {
            for(int kol = 0; kol < antKol; kol++) {
                ruter[rad][kol].leggTilNaboer();
            }
        }
    }

    protected Rute hentRute(int rad, int kol) {
        if(rad < 0 || rad >= antRad || kol < 0 || kol >= antKol) {
            return null;
        }
        return ruter[rad][kol];
    }

    // protected String hentAlternativeAapninger(int rad, int kol) {
    //     String strAapninger = "";
    //     for(Aapning aapning : aapninger) {
    //         if(aapning.rad != rad && aapning.kol != kol) {
    //             strAapninger += "(" + aapning.rad + ", " + aapning.kol + ") ";
    //         }
    //     }
    //     return strAapninger;
    // }

    @Override
    public String toString() {
        String utskrift = "\n";
        for(int rad = 0; rad < antRad; rad++) {
            String radstreng = "";
            for(int kol = 0; kol < antKol; kol++) {
                radstreng += ruter[rad][kol];
            }
            utskrift += radstreng + "\n";
        }
        return utskrift;
    }

}
