package app;
import java.sql.*;
import java.util.*;
import java.math.BigDecimal;
//import java.util.logging.*;

public class ProductRepository {
    private Connection conn;
    
    ProductRepository(){
        conn = null;
    }
    ProductRepository(Connect query){
        conn = query.getConnection();
    }
    
    public ArrayList<Product> loadProducts() throws SQLException {
        if(conn==null)
            throw new SQLException("няма връзка с базата");
        
        ArrayList<Product> list = new ArrayList<Product>();
        
        String sql = "SELECT product_id, name, price, quantity FROM products";
        
        try(Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)){
            while(rs.next()){
                Product product = new Product();
                product.setProductID(rs.getInt("product_id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getBigDecimal("price"));
                product.setQuantity(rs.getInt("quantity"));
                
                list.add(product);
            }
        }
        return list;
    }
    
    public boolean addProduct(String name, BigDecimal price, int quantity) throws SQLException{
        if (conn==null) {
            throw new SQLException("няма връзка с базата");
        }
        int rows = 0;
        String sql = "INSERT into products (name, price, quantity) VALUES (?,?,?)";
        try(PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, name);
            stmt.setBigDecimal(2, price);
            stmt.setInt(3, quantity);
            
            rows = stmt.executeUpdate();
            System.out.println("Rows affected: " + rows);
        }
        return rows > 0;
    }
    public boolean delete(int product_id) throws SQLException{
        String sql = "DELETE FROM products where product_id = ?";
        int rows = 0;
        try(PreparedStatement stmt = conn.prepareStatement(sql);)
        {
            stmt.setInt(1, product_id);
            rows = stmt.executeUpdate();
            System.out.printf("Rows affected: %d", rows);
        }
        return rows > 0;
    }
    
    public boolean update(Product product) throws SQLException{
        if(conn==null){
            throw new SQLException("nqma vryzka");
        }
        int rows = 0;
        String sql = "UPDATE products SET name=?, price=?, quantity=? where product_id=?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, product.getName());
            stmt.setBigDecimal(2, product.getPrice());
            stmt.setInt(3, product.getQuantity());
            stmt.setInt(4, product.getProductID());
            rows = stmt.executeUpdate();
            System.out.println("Rows affected: " + rows);
        }
        
        return rows > 0;
    }
    
}
