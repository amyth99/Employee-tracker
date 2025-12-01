
package Employee_tracker;

import java.sql.*;
public class ConnectClass   
{
    Connection con;
    Statement stm;
        
    ConnectClass()
    {
        try 
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_tracker","root","amith");
            stm=con.createStatement();
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
    }
    public static void main(String[] args)
    {
        new ConnectClass();
    }
}
