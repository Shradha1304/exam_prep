package online_shopping_system;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShoppinStore {
    private List<Product> products;
    private Map<Integer,Customer> customers;

    public ShoppinStore(){
        this.products=new ArrayList<>();
        this.customers=new HashMap<>();
    }

    public boolean addProduct(Product product){
        if(product==null){
            throw new IllegalArgumentException("Product cannot be null");
        }
        if(products.contains(product)){
            System.out.println("product already in the cart");
            return false;
        }
        products.add(product);
        return true;
    }

    public boolean registerCustomer(Customer customer){
        if(customer==null){
            return false;
        }
        if (customers.containsKey(customer.getCustomerID())){
            return false;
        }
        customers.put(customer.getCustomerID(),customer);
        return true;

    }

    public Product findProduct(int productID){
        for (Product p : products){
            if (p.getProductID()==productID){
                return p;
            }
        }
        return null;
    }

    public void purchaseProduct(int customerID,int productID){
         Product pr=findProduct(productID);
        if (customers.containsKey(customerID) & pr!=null){
            if (pr.getStock()>0){
                Customer customer=customers.get(customerID);
                customer.addToCart(pr);
                System.out.println(pr.getName()+ "pruchase by " + customer.getName());
            }
            else{
                throw new IllegalArgumentException("product out of stock");
            }


        }
        else{
            throw new IllegalArgumentException("customer not found");
        }
    }

    public List<Product> getAvailableProducts(){
        List<Product> availProducts= new ArrayList<>();
        for (Product p : products){
            if (p.getStock()>0){
                availProducts.add(p);
            }
        }
        return availProducts;
    }

}

