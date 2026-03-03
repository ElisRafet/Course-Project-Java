package app;
import java.sql.*;
import java.util.*;
//import java.util.logging.*;

public class UserRepository {
    private Connection conn;
    
    UserRepository(){
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:nuts_shop.db");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    
    UserRepository(Connect conn){
        this.conn = conn.getConnection();
    }
    
    
    public User login(String username, char[] password) throws SQLException{
        if(conn==null)
            throw new SQLException("няма връзка с базата");
        User user = null;
        String sql = "select id, username, role from users "
                + "where username = ? AND password = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, username);
            String pass = new String(password);
            stmt.setString(2, pass);
            pass = null;
            Arrays.fill(password, '\0');
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                user = new User(rs.getInt("id"), rs.getString("username"), rs.getString("role"));
            }
        }
        return user;
    }
    
    public boolean register(String username, char[] password, String first_name, String last_name) throws SQLException{
        if (conn==null) {
            throw new SQLException("няма връзка с базата");
        }
        int rows = 0;
        String sql = "INSERT into users (username, password, first_name, last_name) VALUES (?,?,?,?)";
        try(PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, username);
            String pass = new String(password);
            stmt.setString(2, pass);
            pass = null;
            Arrays.fill(password, '\0');
            stmt.setString(3, first_name);
            stmt.setString(4, last_name);
            
            rows = stmt.executeUpdate();
            System.out.println("Rows affected: " + rows);
        }
        return rows > 0;
    }
    
    
    
}
