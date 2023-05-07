abstract class Rute {
    int rad, kol;
    Labyrint lab;
    Rute nord, soer, vest, oest;

    Rute(int rad, int kol, Labyrint lab) {
        this.rad = rad; this.kol = kol;
        this.lab = lab;
    }

    public abstract void finn(Rute fra);

}