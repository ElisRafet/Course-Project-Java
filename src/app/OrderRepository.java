package app;
import java.sql.*;
import java.util.*;
import java.util.logging.*;

public class OrderRepository {
    private Connection conn;
    
    OrderRepository(){
        conn = null;
    }
    OrderRepository(Connect conn){
        this.conn = conn.getConnection();
    }
    public int addOrder(Order order) throws SQLException {
        String sql = "INSERT INTO orders (user_id, order_date, total_price) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, 2);
            stmt.setTimestamp(2, new Timestamp(order.getOrderDate().getTime()));
            stmt.setDouble(3, order.getTotalPrice());

            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
                else {
                    throw new SQLException("Грешка");
                }
            }
        }
    }
}
