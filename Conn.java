package travel.management.system;
import java.sql.*;

public class Conn {
    Connection c;// part of sql
    Statement s;
    Conn()
    {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/travelmanagementsystem", "root", "aayansh@30");//this is our connection string
            s = c.createStatement();

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

}
