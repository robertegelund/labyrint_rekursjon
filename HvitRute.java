import java.util.List;
import java.util.ArrayList;

class HvitRute extends Rute {
    
    HvitRute(int rad, int kol, Labyrint lab) {
        super(rad, kol, lab);
    }

    @Override
    protected void finn(Rute fra, List<Rute> utvei) {
        /* 
            Naboen til en hvit rute er aldri null, hvis ruta ikke er en aapning. 
            Ergo vil fra == null gjoere at alle veier sjekkes, siden en nabo != null.
        */
        //Stopper hvis ruta allerede er besoekt paa denne veien, ellers gaar sykliske labyrinter i uendelig rekursjon
        if(utvei.contains(this)) return;
        utvei = new ArrayList<>(utvei); utvei.add(this);
        if(fra != nord) nord.finn(this, utvei); if(fra != oest) oest.finn(this, utvei);
        if(fra != soer) soer.finn(this, utvei); if(fra != vest) vest.finn(this, utvei);
    }

    @Override
    public String toString() {
        return ".";
    }

}
