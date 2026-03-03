
package app;

/**
 *
 * @author elisr
 */
public class User {
    
    private int userID;
    private String userName;
    private String firstName;
    private String lastName;
    private String role;
    
    public User(){
        
    }
    //konstruktor za nov user
    public User(String userName, String firstName, String lastName){
        this.userName = userName;
        this.firstName = firstName;
        this.lastName = lastName;
    }
    //konstruktori za veche syshtestvuvash user
    public User(int userID, String userName, String firstName, String lastName, String role){
        this.userID = userID;
        this.userName = userName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
    }
    public User(int userID, String userName, String role){
        this.userID = userID;
        this.userName = userName;
        this.role = role;
    }
    //popitay dali e nujen
    public User(int userID){
        this.userID = userID;
    }
    //popitay dali e nujen
    public User(String userName) {
        this.userName = userName;
    }
    
    public void setUserId(int userID){
        this.userID = userID;
    }
    public void setUserName(String userName){
        this.userName = userName;
    }
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }
    public void setRole(String role){
        this.role = role;
    }
    public String getRole(){
        return role;
    }
    
    @Override
    public String toString(){
        return firstName + " " + lastName;
    }
    /*
    * Връща количеството в кг (пример: 4500 → 4.5)
     
    public double getQuantityInKg() {
        return quantityInGrams / 1000.0;
    }
    
    * Позволява да зададеш количество в килограми (пример: 4.5 → 4500)
     
    public void setQuantityInKg(double kilograms) {
        this.quantityInGrams = (int) Math.round(kilograms * 1000);
    }

    @Override
    public String toString() {
        return name + " (" + getQuantityInKg() + " kg)";
    }
    */
}
