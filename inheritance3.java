class vehicle{
    int regno;
    String brand;
    int rent;
    vehicle()
    {
        this.regno=0;
        this.brand=null;
        this.rent=0;
        System.out.println("Vehicle : placeholder entries");
    }
    vehicle(int regno,String brand,int rent)
    {
        this.regno=regno;
        this.brand=brand;
        this.rent=rent;
        System.out.println("Vehicle : fully specified");

    }
}
class car extends vehicle{
    int seats;
    boolean ac;
    car()
    {
        super();
        this.seats=0;
        this.ac=null;
                System.out.println("car : placeholder entries");

    }
    car(int regno,String brand,int rent,int seats,boolean ac)
    {
        super(regno,brand,rent);
        this.seats=seats;
        this.ac=ac;
        System.out.println("Vehicle : fully specified");

    }
    car(vehicle v2,int seats,boolean ac){
        this.regno=v2.regno;
        this.brand=v2.brand;
        this.rent=v2.rent;
        this.seats=seats;
        this.ac=ac;
        System.out.println("Vehicle : clones");

    }
   
    }
public class inheritance3 {
    public static void main(String args[])
    {
        vehicle v2=new vehicle;
        car c=new car(v2);
    }
}
