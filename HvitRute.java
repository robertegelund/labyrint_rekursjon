class HvitRute extends Rute {
    
    HvitRute(int rad, int kol, Labyrint lab) {
        super(rad, kol, lab);
    }

    @Override
    protected void finn(Rute fra) {
        /* 
            Naboen til en hvit rute er aldri null, hvis ruta ikke er en aapning. 
            Ergo vil fra == null gjoere at alle veier sjekkes, siden en nabo != null.
        */
        if(fra != nord) nord.finn(this); if(fra != oest) oest.finn(this);
        if(fra != soer) soer.finn(this); if(fra != vest) vest.finn(this);
    }

    @Override
    public String toString() {
        return ".";
    }

}
