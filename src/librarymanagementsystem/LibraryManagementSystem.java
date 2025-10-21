package librarymanagementsystem;

import java.sql.Connection;
import java.sql.SQLException;
import librarymanagementsystem.db.DatabaseConnection;

public class LibraryManagementSystem {

    public static void main(String[] args) {
        System.out.println("Hello World");
        
        try(Connection conn = DatabaseConnection.getConnection()){
            
        }catch(SQLException e){
            System.out.println("An error occured: " + e.getMessage());
        }
    }
    
}
