package vehicle_rental_system;
import java.util.Objects;

public class Vehicle {
    private String registrationNumber ;
    private String brand;
    private String model;
    private VehicleType type;
    private double rentalPrice;
    private boolean available;

    Vehicle(String registrationNumber,String brand,String model,VehicleType type,double rentalPrice,boolean available){
        setregistrationNumber(registrationNumber);
        setType(type);
        setRentalPrice(rentalPrice);
        setAvailable(available);
        setBrand(brand);
        setModel(model);
    }

    public String getregistrationNumber(){
        return this.registrationNumber;
    }
    public String getBrand(){
        return this.brand;
    }
    public String getModel(){
        return this.model;
    }
    public VehicleType getType(){
        return this.type;
    }
    public double getRentalPrice(){
        return this.rentalPrice;
    }
    public boolean getAvailable(){
        return this.available;
    }
    public void setregistrationNumber(String registationNumber){
        if(registationNumber==null || registationNumber.isEmpty()){
            throw new IllegalArgumentException("registation number cannot be empty");
        }
        this.registrationNumber=registationNumber;
    }
    public void setBrand(String brand){
        if (brand.length()<3){
            throw new IllegalArgumentException("brand name should be atleast 3 letters");
        }
        this.brand=brand;
    }
    public void setModel(String model){
        if(model.length()<=1){
            throw new IllegalArgumentException("model name cannot be single letter");
        }
        this.model=model;
    }
    public void setType(VehicleType type){
        this.type=type;
    }
    public void setRentalPrice(double rentalPrice){
        if(rentalPrice<100 || rentalPrice>1000){
            throw new IllegalArgumentException("price must be between 100 to 1000");
        }
        this.rentalPrice=rentalPrice;
    }
    public void setAvailable(boolean available){
        this.available=available;
    }

    @Override 
    public String toString(){
        return "registration number : "+registrationNumber+"brand : "+brand+"model: "+model+"type :"+type+"rental price :"+ rentalPrice+"availabe : "+available;
    }

    @Override 
    public boolean equals(Object obj){
        if (this==obj){
            return true;
        }
        if(obj==null || obj.getClass()!= this.getClass()){
            return false;
        }
        Vehicle other=(Vehicle) obj;
        return this.registrationNumber.equals(other.registrationNumber);
    }

    @Override 
    public int hashCode(){
        return Objects.hash(registrationNumber);
    }
}
