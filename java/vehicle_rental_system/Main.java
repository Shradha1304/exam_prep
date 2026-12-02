package vehicle_rental_system;

public class Main {
    public static void main(String[] args){
        RentalAgency r=new RentalAgency();
        Vehicle v1 = new Vehicle("AB123", "BMW", "X5",
                         VehicleType.SUV, 101.0, true);

Vehicle v2 = new Vehicle("CD456", "Honda", "CBR",
                         VehicleType.BIKE, 120.0, true);

Vehicle v3 = new Vehicle("EF789", "Ford", "Transit",
                         VehicleType.VAN, 234.0, true);

       r.addVehicle(v1);
       r.addVehicle(v2);
       r.addVehicle(v3);


       Customer c1= new Customer(101,"Shradha");
       Customer c2= new Customer(102,"Rohit");

       c1.rentVehicle(v3);
       try{
        c2.rentVehicle(v3);
       }
       catch(Exception e){
        System.out.println("Vehicle already taken");
       }
       
    }
}
