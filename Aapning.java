class Aapning extends HvitRute {
    
    Aapning(int rad, int kol, Labyrint lab) {
        super(rad, kol, lab);
    }

    @Override
    public void finn(Rute fra) {
        System.out.println("(" + rad + ", " + kol + ")");
    }

}
