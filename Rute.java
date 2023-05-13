import java.util.List;

abstract class Rute {
    protected Labyrint lab;
    protected int rad, kol;
    protected Rute nord, soer, vest, oest;

    Rute(int rad, int kol, Labyrint lab) {
        this.rad = rad; this.kol = kol;
        this.lab = lab;
    }
    
    protected void leggTilNaboer() {
        nord = lab.hentRute(rad-1, kol);
        soer = lab.hentRute(rad+1, kol);
        vest = lab.hentRute(rad, kol-1);
        oest = lab.hentRute(rad, kol+1);
    }

    protected abstract void finn(Rute fra, List<Rute> utvei);
    
}