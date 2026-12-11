import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
class Labyrint {
    private int antRad, antKol;
    private Rute[][] ruter;
    private List<List<Rute>> utveierFraOppgittStart = new ArrayList<>();

    Labyrint(String filnavn) {
        Scanner sc = lesFil(filnavn);
        try {
            lagRutearray(sc);
            lagLabyrint(sc);
        } catch(InputMismatchException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
        leggTilNaboer();
        System.out.println("\nSlik ser labyrinten ut:\n" + this);
    }

    public void finnUtVeiFra(int rad, int kol) {
        Rute rute = hentRute(rad, kol);
        if(rute != null) {
            rute.finn(null, new ArrayList<Rute>());
        } else {
            System.out.println("Du kan ikke starte i en rute som er utenfor labyrinten.");
        }
    }

    public void leggTilUtvei(List<Rute> utvei) {
        utveierFraOppgittStart.add(utvei);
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

    private void lagRutearray(Scanner sc) throws InputMismatchException {
        //Kaster unntak om foerste linje ikke har to positive heltall (antall rader og kolonner)
        if(sc.hasNextInt()) antRad = sc.nextInt();
        if(sc.hasNextInt()) antKol = sc.nextInt();
        if(antRad <= 0 || antKol <= 0) {
            throw new InputMismatchException(
                "\n[ERROR] Foerste linje i filen maa inneholde antall rader og kolonner. Programmet avsluttes.\n"
            );
        }
        ruter = new Rute[antRad][antKol];
        if(sc.hasNextLine()) sc.nextLine();
    }

    private String formaterRad(int radNr, String rad) throws InputMismatchException {
        //Kaster unntak om det finnes flere rader enn oppgitt i filen
        if(radNr >= antRad) {
            throw new InputMismatchException(
                "\n[ERROR] Filen har flere rader enn oppgitt i filen. Programmet avsluttes.\n"
            );
        }

        //Ignorerer eventuelle mellomrom mellom tegnene
        rad = rad.replace(" ", "");

        //Sjekker om det finnes flere eller færre kolonner enn oppgitt i filen
        if(rad.length() != antKol) {
            throw new InputMismatchException(
                "\n[ERROR] Det finnes et annet antall kolonner enn oppgitt i filen. " + 
                "Programmet avsluttes.\n"
            );
        }

        return rad;
    }

    private void lagLabyrint(Scanner sc) {
        int radNr = 0;
        while(sc.hasNextLine()) {
            String rad = sc.nextLine();
            //Ignorerer blanke linjer
            if(rad.trim().isEmpty()) continue;
            leggTilRute(radNr, formaterRad(radNr, rad).split(""));
            radNr++;
        }
        sc.close();

        //Kaster unntak om det finnes faerre rader enn oppgitt i filen
        if(radNr < antRad) {
            throw new InputMismatchException(
                "\n[ERROR] Filen har faerre rader enn oppgitt i filen. Programmet avsluttes.\n"
            );
        }
    }

    private void leggTilRute(int rad, String[] radArr) throws InputMismatchException {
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
            } else {
                throw new InputMismatchException(
                    "\n[ERROR] Det finnes andre tegn enn . og #. Programmet avsluttes.\n"
                );
            }
        }
    }
    
    public Rute hentRute(int rad, int kol) {
        if(rad < 0 || rad >= antRad || kol < 0 || kol >= antKol) {
            return null;
        }
        return ruter[rad][kol];
    }

    private void leggTilNaboer() {
        for(int rad = 0; rad < antRad; rad++) {
            for(int kol = 0; kol < antKol; kol++) {
                ruter[rad][kol].leggTilNaboer();
            }
        }
    }

    public void printKortesteUtvei() {
        if(utveierFraOppgittStart.size() == 0) return;
        utveierFraOppgittStart.sort( (utveiA, utveiB) -> utveiA.size() - utveiB.size());
        System.out.println("\nKorteste utvei fra koordinatene du skrev inn: ");
        List<Rute> kortesteUtvei = utveierFraOppgittStart.get(0);
        kortesteUtvei.forEach( item -> {
            System.out.print( "(" + item.rad + ", " + item.kol + ")");
            if( kortesteUtvei.indexOf(item) != kortesteUtvei.size()-1) System.out.print(" -> ");
        });
        System.out.println(); System.out.print(this);
        utveierFraOppgittStart = new ArrayList<>();
    }

    @Override
    public String toString() {
        String utskrift = "\n";
        for(int rad = 0; rad < antRad; rad++) {
            String radstreng = "";
            for(int kol = 0; kol < antKol; kol++) {
                Rute rute = ruter[rad][kol];
                if(utveierFraOppgittStart.size() != 0 && utveierFraOppgittStart.get(0).contains(rute)) {
                    radstreng += "O";
                } else {
                    radstreng += ruter[rad][kol];
                }
            }
            utskrift += radstreng + "\n";
        }
        return utskrift;
    }

}
