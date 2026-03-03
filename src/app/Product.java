package app;
import java.math.BigDecimal;

public class Product {
    private int productID;
    private String name;
    private BigDecimal price;   // цена за 1 кг
    private int quantity;     
    
    public Product(){
        
    }
    
    public Product(int productID, String name, BigDecimal price, int quantity){
        this.productID = productID;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    
    public Product(String name, BigDecimal price, int quantity){
        this.name= name;
        this.price = price;
        this.quantity = quantity;
    }
    
    public void setProductID(int productID){
        this.productID = productID;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setPrice(BigDecimal price){
        this.price = price;
    }
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    
    public int getProductID(){
        return productID;
    }
    public String getName(){
        return name;
    }
    public BigDecimal getPrice(){
        return price;
    }
    public int getQuantity(){
        return quantity;
    }
    
    public Object[] toArray(){
        return new Object[]{productID, name, price,quantity };
    }
    
    @Override
    public String toString(){
        return name;
    }
    
    
}
