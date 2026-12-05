package online_shopping_system;
import java.util.Objects;
public class Product {
    private int productID;
    private String name;
    private ProductCategory category;
    private double price;
    private int stock;
    public Product(int productID, String name, ProductCategory category, double price, int stock) {
        this.productID = productID;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }
    public int getProductID() {
        return productID;
    }
    public void setProductID(int productID) {
        this.productID = productID;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public ProductCategory getCategory() {
        return category;
    }
    public void setCategory(ProductCategory category) {
        this.category = category;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    @Override
    public String toString() {
        return "Product [productID=" + productID + ", name=" + name + ", category=" + category + ", price=" + price
                + ", stock=" + stock + "]";
    }
    

    @Override 
    public boolean equals(Object obj){
        if (this==obj){
            return true;
        }

        if(obj==null || obj.getClass()!=this.getClass()){
            return false;
        }

        Product other=(Product) obj;
        return this.productID==other.productID;
    }

    @Override 
    public int hashCode(){
        return Objects.hash(productID);
    }
}
