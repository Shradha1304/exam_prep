package vehicle_rental_system;
import java.util.HashSet;
import java.util.Set;

public class Customer {
    private int customerid;
    private String name;
    private Set<Vehicle> rentedVehicles;

    Customer(int customerid,String name){
        this.customerid=customerid;
        this.name=name;
        this.rentedVehicles=new HashSet<>();
    }

    public int getCustomerID(){
        return this.customerid;
    }
    public String getName(){
        return this.name;
    }
    public Set<Vehicle> getrentedVehicle(){
        return rentedVehicles;
    }
    public void setCustomerID(int customerid){
        this.customerid=customerid;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setrentedVehicle(Set<Vehicle> rentedVehicles){
        this.rentedVehicles=rentedVehicles;
    }

    public void rentVehicle(Vehicle vehicle){
        if (vehicle.getAvailable()!=true){
            throw new IllegalStateException("Vehicle is not available");
        }
        rentedVehicles.add(vehicle);
        vehicle.setAvailable(false);
        
    }

    

    

}
