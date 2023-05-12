class Aapning extends HvitRute {
    
    Aapning(int rad, int kol, Labyrint lab) {
        super(rad, kol, lab);
    }

    @Override
    protected void finn(Rute fra) {
        String koord = "(" + rad + ", " + kol + ")";
        if(fra != null) {
            System.out.println(koord);
        } else {
            System.out.println("* Du gikk direkte til aapningen " + koord);
        }
    }

}
