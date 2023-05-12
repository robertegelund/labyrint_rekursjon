abstract class Rute {
    int rad, kol;
    Labyrint lab;
    Rute nord, soer, vest, oest;

    Rute(int rad, int kol, Labyrint lab) {
        this.rad = rad; this.kol = kol;
        this.lab = lab;
    }
    
    public void leggTilNaboer() {
        nord = lab.hentRute(rad-1, kol);
        soer = lab.hentRute(rad+1, kol);
        vest = lab.hentRute(rad, kol-1);
        oest = lab.hentRute(rad, kol+1);
    }

    public abstract void finn(Rute fra);
    
}