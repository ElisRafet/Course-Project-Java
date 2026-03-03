
package app;

import java.util.*;
/**
 *
 * @author elisr
 */
public class Order {
    private int orderID;
    private int userID;
    private Date orderDate;
    private double totalPrice;
    private List<OrderItem> items;
    
    public Order(int userID, Date orderDate, double totalPrice) {
        this.userID = userID;
        this.orderDate = orderDate;
        this.totalPrice = totalPrice;
        this.items = new ArrayList<>();
    }
    
    public void setOrderID(int orderID){
        this.orderID = orderID;
    }
    public void setUserID(int userID){
        this.userID = userID;
    }
    public void setOrderDate(Date orderDate){
        this.orderDate = orderDate;
    }
    public void setTotalPrice(double totalPrice){
        this.totalPrice = totalPrice;
    }
    public void setItems(List<OrderItem> items){
        this.items =items;
    }
    
    public int getOrderID(){
        return orderID;
    }
    public int getUserID(){
        return userID;
    }
    public Date getOrderDate(){
        return orderDate;
    }
    public double getTotalPrice(){
        return totalPrice;
    }
    public List<OrderItem> getItems(){
        return items;
    }
    
    public void addItem(OrderItem item) {
        items.add(item);
    }
    
    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderID +
                ", userId=" + userID +
                ", orderDate=" + orderDate +
                ", totalPrice=" + totalPrice +
                ", items=" + items +
                '}';
    }
    
}
