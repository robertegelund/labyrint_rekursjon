class HvitRute extends Rute {
    
    HvitRute(int rad, int kol, Labyrint lab) {
        super(rad, kol, lab);
    }

    @Override
    protected void finn(Rute fra) {
        if(fra == null) {
            nord.finn(this); soer.finn(this); vest.finn(this); oest.finn(this);
        } else if(fra == nord) {
            oest.finn(this); vest.finn(this); soer.finn(this);
        } else if(fra == soer) {
            nord.finn(this); oest.finn(this); vest.finn(this);
        } else if(fra == vest) {
            nord.finn(this); oest.finn(this); soer.finn(this);
        } else if(fra == oest) {
            nord.finn(this); soer.finn(this); vest.finn(this);
        }
    }

    @Override
    public String toString() {
        return ".";
    }

}
