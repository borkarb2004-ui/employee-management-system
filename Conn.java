
package employee.management.system;
import java.sql.*;

public class Conn {

    Connection c;
    Statement s;

    public Conn() {

        try{

            Class.forName("org.postgresql.Driver");

            c = DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/employeedb",
            "postgres",
            "info2026"
            );

            s = c.createStatement();

            System.out.println("Database Connected");

        }catch(Exception e){
            e.printStackTrace();
        }

    }
}
     
    
    
