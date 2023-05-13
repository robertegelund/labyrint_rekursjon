import java.util.ArrayList;
import java.util.List;

class Aapning extends HvitRute {
    
    Aapning(int rad, int kol, Labyrint lab) {
        super(rad, kol, lab);
    }

    @Override
    protected void finn(Rute fra, List<Rute> utvei) {
        String koord = "(" + rad + ", " + kol + ")";
        if(fra != null) {
            System.out.println(koord);
            utvei = new ArrayList<>(utvei); utvei.add(this);
            lab.leggTilUtvei(utvei);
        } else {
            System.out.println("*Du gikk direkte til aapningen " + koord);
        }
    }

}
