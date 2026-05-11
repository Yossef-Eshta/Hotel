public class Hotel extends Building implements  Comparable <Hotel > {

    private int Noofrooms;

    public Hotel ( String address, int nooffloors, int Noofrooms){
        super(address,nooffloors);
        this.Noofrooms= Noofrooms;
    }

    public int getNoofrooms() {
        return Noofrooms;
    }

    public void setNoofrooms(int Noofrooms) {
        this.Noofrooms = Noofrooms;
    }

    @Override
    public boolean equals(Object obj){
        Hotel h = (Hotel) obj;
        return (getaddress().equals(h.getaddress()) && getnooffloors()==h.getnooffloors() && getNoofrooms()==h.getNoofrooms() );
    }

    public int compareTo(Hotel H){
        if (this.Noofrooms > H.Noofrooms ){
            return 1;
        }

        else if (this.Noofrooms < H.Noofrooms){
            return -1;
        }

        else {
            return 0;
        }

    }
    @Override
    public String toString() {
        return  " { Adress OF Hotel : ("+ getaddress() +
                " ), Num OF Floors:  " + getnooffloors() +
                " ,NUM OF  Rooms: " + Noofrooms +"}";
    }
}
