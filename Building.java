public  abstract class Building{

    String address;
    int nooffloors ;


    public Building (){
    }

    public Building (String address, int nooffloors){
        this.address= address;
        this.nooffloors=nooffloors;
    }

    public String getaddress(){
        return address;
    }

    public int getnooffloors(){
        return nooffloors;
    }

    public void setAddress(String address){
        this.address=address;
    }

    public void setnooffloors(int nooffloors) {
        this.nooffloors = nooffloors;
    }

    public  String toString(){
        return "THE ADDRESS IS " + address + "THE NUM OF FLOORS = " + nooffloors;
    }
}

