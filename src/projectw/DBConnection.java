
package projectw;
import java.sql.Connection;
import java.sql.DriverManager;




public class DBConnection {


    public static Connection connect(){

        try{
            Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost/student_system",
            "root",
            ""
            );

            return con;

        }catch(Exception e){
            System.out.println(e);
            return null;
        }

    }

}
    

