import java.util.ArrayList;
import java.util.*;
import java.io.*;

public class display {
    public static void main(String[] args) {

        ArrayList <Hotel> list = new ArrayList < Hotel> ();

        try{
            File f = new File ("info.txt");
            Scanner sc = new Scanner (f);
            String address;
            int  nooffloors,Noofrooms;

            while (sc.hasNext()) {
                address = sc.next();
                nooffloors = sc.nextInt();
                Noofrooms = sc.nextInt();
                Hotel H = new Hotel(address, nooffloors, Noofrooms);
                if (!(list.contains(H)))
                    list.add(H);
                else
                    System.out.println("Hotel already exist ");
            }

            sc.close();
        }
        catch (Exception e){
            System.out.println(e);
        }

        int max=-1;
        Hotel maximumNoofrooms = null;

        for( Hotel x: list )
            if (x.getNoofrooms() > max ){
                maximumNoofrooms =x;
                max = x.getNoofrooms();
            }

        Collections.sort(list);
        System.out.println("the Hotel that has the maximum number of rooms=> "  +  maximumNoofrooms);
        for (Hotel x: list )
            System.out.println(x);
    }
}


