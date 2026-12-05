package online_shopping_system;
import java.util.Set;
import java.util.HashSet;
public class Customer {
    int customerID;
    String name;
    Set<Product> shoppingCart ;
    public Customer(int customerID, String name) {
        this.customerID = customerID;
        this.name = name;
        this.shoppingCart = new HashSet<>();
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
    public Set<Product> getShoppingCart() {
        return shoppingCart;
    }
    public void setShoppingCart(Set<Product> shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public boolean addToCart(Product product){
        if (product==null){
            throw new IllegalArgumentException("product cannot be empty");
        }
        if (shoppingCart.contains(product)){
            return false;
        }
        shoppingCart.add(product);
        return true;
    }

    
}
