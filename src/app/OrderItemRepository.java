package app;

import java.sql.*;
import java.util.*;
import java.util.logging.*;

public class OrderItemRepository {
    private Connection conn;
    
    OrderItemRepository(){
        conn = null;
    }
    OrderItemRepository(Connect conn){
        this.conn = conn.getConnection();
    }
    
    public void addOrderItem(OrderItem item) throws SQLException {
        String sql = "INSERT INTO order_items (order_id, product_id, name, quantity, price_each) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, item.getOrderID());
            stmt.setInt(2, item.getProductID());
            stmt.setString(3, item.getName());
            stmt.setInt(4, item.getQuantiyt());
            stmt.setDouble(5, item.getEachPrice());
            stmt.executeUpdate();
        }
    }
    
    
}
