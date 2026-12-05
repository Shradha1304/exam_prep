package cinema_booking_system;
import java.util.Set;
import java.util.HashSet;

public class Customer {
    private int customerID;
    private String name;
    private Set<Movie> bookedMovies;

    public Customer(int customerID,String name){
        this.customerID=customerID;
        this.name=name;
        this.bookedMovies=new HashSet<>();
    }

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Movie> getBookedMovies() {
        return bookedMovies;
    }

    public void setBookedMovies(Set<Movie> bookedMovies) {
        this.bookedMovies = bookedMovies;
    }

    @Override
    public String toString() {
        return "Customer [customerID=" + customerID + ", name=" + name + ", bookedMovies=" + bookedMovies + "]";
    }
    
}
