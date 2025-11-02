//PASO 1. Importe los paquetes requeridos
import java.sql.*;

public class FirstExample {
    // Nombre del controlador JDBC y URL de la base de datos
    //static final String JDBC_DRIVER = "com.mysql.jdbc.Driver";  
    //static final String DB_URL = "jdbc:mysql://localhost/EMP";
    static final String JDBC_DRIVER = "org.postgresql.Driver";  
    static final String DB_URL = "jdbc:postgresql://localhost/northwind";
   
    //  Credenciales de base de datos
    static final String USER = "postgres";
    static final String PASS = "123";
   
    public static void main(String[] args) {
        Connection conn = null;
        Statement stmt = null;
        try{
            //PASO 2: Registre el controlador JDBC
            //Class.forName("com.mysql.jdbc.Driver");
            Class.forName("org.postgresql.Driver");

            //PASO 3: abrir una conexión
            System.out.println("Conectando a la base de datos ...");
            conn = DriverManager.getConnection(DB_URL,USER,PASS);

            //PASO 4: ejecutar una consulta SQL
            System.out.println("Creando declaración SQL ...");
            stmt = conn.createStatement();
            String sql;
            //sql = "SELECT * FROM Employees";
            //ResultSet rs = stmt.executeQuery(sql);
            sql = "INSERT INTO categories VALUES ( 9, 'Zara', 'Ali')";
            stmt.executeUpdate(sql);
            System.out.println("Inserted records into the table...");
            
            /*
            //PASO 5: extraer datos del conjunto de resultados
            while(rs.next()){
                //Recuperar por nombre de columna
                int id  = rs.getInt("EmployeeID");
                //int age = rs.getInt("age");
                String age = rs.getString("Title");
                String first = rs.getString("FirstName");
                String last = rs.getString("LastName");

                //Mostrar valores
                System.out.print("ID: " + id);
                System.out.print(", Age: " + age);
                System.out.print(", First: " + first);
                System.out.println(", Last: " + last);
            }
            */
            
            //PASO 6: entorno de limpieza
            //rs.close();
            stmt.close();
            conn.close();
        }catch(SQLException se){
            //Manejar errores para JDBC
            se.printStackTrace();
        }catch(Exception e){
            //Manejar errores para Class.forName
            e.printStackTrace();
        }finally{
            //finalmente, bloque utilizado para cerrar recursos
            try{
                if(stmt != null)
                    stmt.close();
            }catch(SQLException se2){
            }// nada que podamos hacer
            
            try{
                if(conn != null)
                    conn.close();
            }catch(SQLException se){
                se.printStackTrace();
            }//fin finalmente bloque...
        }//fin try
        
        System.out.println("¡Adiós!");
    
    }//fin main
}//end FirstExample