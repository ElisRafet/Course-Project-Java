package app;

/**
 *
 * @author elisr
 */
public class OrderItem {
    private int orderID;
    private int productID;
    private String name;
    private int quantity;
    private double eachPrice;
    
    public OrderItem(){
        
    }
    
    public OrderItem(int orderID, int productID, String name,int quantity, double eachPrice){
        this.orderID = orderID;
        this.productID = productID;
        this.name = name;
        this.quantity = quantity;
        this.eachPrice = eachPrice;
    }
    
    public OrderItem(int productID, String name, int quantity, double eachPrice){
        this.productID = productID;
        this.name = name;
        this.quantity = quantity;
        this.eachPrice = eachPrice;
    }
    
    public void setOrderID(int orderID){
        this.orderID = orderID;
    }
    public void productID(int productID){
        this.productID = productID;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    public void setEachPrice(double eachPrice){
        this.eachPrice = eachPrice;
    }
    public int getOrderID(){
        return orderID;
    }
    public int getProductID(){
        return productID;
    }
    public String getName(){
        return name;
    }
    public int getQuantiyt(){
        return quantity;
    }
    public double getEachPrice(){
        return eachPrice;
    }
    
    @Override
    public String toString() {
        return name + "   " + quantity*eachPrice;
    }
    
    
}
