package vt49;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Vt49 {

    public static void main(String[] args) throws SQLException{
        
        
        //JDBC driver nombre y base de datos URL
        final String JDBC_DRIVER = "org.postgresql.Driver";
        final String DB_URL = "jdbc:postgresql://localhost:5432/nortwind";
        
        //base de datos credenciales
        final String USER = "postgres";
        final String PASS = "123";
        
        Connection conexion = null;
        
        try{
            Class.forName(JDBC_DRIVER);
            conexion = DriverManager.getConnection(DB_URL, USER, PASS);
            
           PreparedStatement st = conexion.prepareStatement("INSERT INTO categories(CategoryName, Description) VALUES('prueba1', 'prueba1')");
           st.executeUpdate();
           st.close();
           
        } catch(Exception e){
            e.getMessage();
        }finally{
            if(conexion != null){
                if(!conexion.isClosed()){
                    conexion.close();
                }
            }
        }
        
        
    }
    
}
