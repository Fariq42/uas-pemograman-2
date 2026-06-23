package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;

public class Koneksi {
    Connection conn;
    public Connection connect(){
        try{
            String url="jdbc:mysql://localhost/studiofoto";
            String user="root";
            String pass="";
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn=DriverManager.getConnection(
            url,user,pass);
            System.out.println("Koneksi Berhasil");
        }
        catch(Exception e){
            System.out.println(e);
        }
        return conn;
    }
}