package online_shopping_system;

public class Main {
    public static void main(String[] args){
        ShoppinStore s=new ShoppinStore();

        Product p1= new Product(101, "Laptop", ProductCategory.ELECTRONICS, 650, 3);
        Product p2= new Product(102, "T-shirt", ProductCategory.CLOTHING, 20, 2);
        Product p3= new Product(103, "Java Book", ProductCategory.BOOKS, 35, 0);


        s.addProduct(p1);
        s.addProduct(p2);
        s.addProduct(p3);

        Customer c1=new Customer(201, "Alice");
        Customer c2= new Customer(202, "Bob");

        s.registerCustomer(c1);
        s.registerCustomer(c2);
        s.purchaseProduct(201,101);
        s.purchaseProduct(202,102);

        try{
            s.purchaseProduct(202,103);

        }
        catch(Exception e)
{
    System.out.println("Out of stock");
}
        System.out.println(s.getAvailableProducts());

    }
}
