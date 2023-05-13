import java.util.List;

class SortRute extends Rute {

    SortRute(int rad, int kol, Labyrint lab) {
        super(rad, kol, lab);
    }

    @Override
    protected void finn(Rute fra, List<Rute> utvei) {
        if(fra == null) {
            System.out.println("*Du kan ikke starte i en sort rute.");
        }
    }

    @Override
    public String toString() {
        return "#";
    }

}
