import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class Labyrint {
    private int antRad, antKol;
    private Rute[][] ruter;

    Labyrint(String filnavn) {
        lagLabyrint(lesFil(filnavn));
        leggTilNaboer();
        System.out.println("\nSlik ser labyrinten ut:");
        System.out.println(this);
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

    private String formaterFil(Scanner sc) {
        antRad = sc.nextInt(); antKol = sc.nextInt();
        ruter = new Rute[antRad][antKol];
        sc.nextLine();
        
        String nyttFormat = "";

        //Ignorerer mellomrom mellom tegnene
        String rad = sc.nextLine().replace(" ", "");

        //Ignorerer blanke linjer og blanke linjer med mellomrom
        while(rad.length() == 1) {
            rad = sc.nextLine().replace(" ", "");
        }

        //Sjekker om det finnes flere kolonner enn oppgitt
        if(rad.length() > antKol) {
            System.out.println("\nEn linje har for mange kolonner. Programmet avsluttes.\n");
            System.exit(1);
        }

        nyttFormat += rad + "\n";

        System.out.println(
            "\n[ERROR] Filen inneholder andre tegn enn . og #\n" + 
            "Programmet avsluttes.\n"
        );
        System.exit(1);

        sc.close();

        return nyttFormat;
    }

    private void lagLabyrint(String[] radArr) {
        for(int rad = 0; rad < antRad; rad++) {
            for(int kol = 0; kol < antKol; kol++) {
                boolean ruteErLangsKanten = false;
                if( (rad == 0) || (rad == antRad-1) || (kol == 0) || (kol == antKol-1) ) {
                    ruteErLangsKanten = true;
                }

                if(radArr[kol].equals("#")) {
                    ruter[rad][kol] = new SortRute(rad, kol, this);
                } else if(radArr[kol].equals(".") && ruteErLangsKanten) {
                    ruter[rad][kol] = new Aapning(rad, kol, this);
                } else if(radArr[kol].equals(".")) {
                    ruter[rad][kol] = new HvitRute(rad, kol, this);
                }
            }
            
        }
    }

    private void leggTilNaboer() {
        for(int rad = 0; rad < antRad; rad++) {
            for(int kol = 0; kol < antKol; kol++) {
                Rute rute = ruter[rad][kol];
                rute.nord = hentRute(rad-1, kol);
                rute.soer = hentRute(rad+1, kol);
                rute.vest = hentRute(rad, kol-1);
                rute.oest = hentRute(rad, kol+1);
            }
        }
    }

    private Rute hentRute(int rad, int kol) {
        try {
            return ruter[rad][kol];
        } catch(ArrayIndexOutOfBoundsException e) {
            return null;
        }
    }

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
