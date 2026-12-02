package vehicle_rental_system;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RentalAgency {
    private List<Vehicle> vehicles;
    private Map<Integer,Customer> customers;

    public RentalAgency(){
        this.vehicles=new ArrayList<>();
        this.customers=new HashMap<>();
    }

    public boolean addVehicle(Vehicle vehicle){
        if (vehicles.contains(vehicle)){
            return false;
        }
        vehicles.add(vehicle);
        return true;
    }

    public void registerCustomer(Customer customer){
        customers.put(customer.getCustomerID(), customer);
    }

    public Vehicle findVehicle(String registrationNumber){
        for (Vehicle v : vehicles){
            if (v.getregistrationNumber().equals(registrationNumber)){
                return v;
            }
        }
        return null;
    }

    public void rentVehicle(int customerid,String registrationNumber){
        Customer customer= customers.get(customerid);
        if(customer==null){
            throw new IllegalArgumentException("customer not found");
        }
        Vehicle vehicle = findVehicle(registrationNumber);
        if (vehicle==null){
            throw new IllegalArgumentException("vehicle not found");
        }

        customer.rentVehicle(vehicle);
    }

    public List<Vehicle> getAvailableVehicles(){
        List<Vehicle> availableVehicles = new ArrayList<>();
        for (Vehicle v: vehicles){
            if (v.getAvailable()==true){
                availableVehicles.add(v);
            }
        }

        return availableVehicles;
    }

}
