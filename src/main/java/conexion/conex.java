
package conexion;


import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;


public class conex {
    
    Connection conectar = null;
    String usuario = "root";
    String contraseña = "1992teamojulio";
    String bd="blogs";
    String ip="localhost";
    String puerto="3307";
    
    String cadena = "jdbc:mysql://"+ip+":"+puerto+"/"+bd;
    
    public Connection estableceConexion(){
        
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conectar = DriverManager.getConnection(cadena, usuario, contraseña);
           // JOptionPane.showMessageDialog(null, "Conexion correcta a la base de datos");
        }
            
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "No se conecto la base de datos" +e.toString()); 
        }
        return conectar;
    }
    
    public void cerrarConexion(){
        
        try{
            if(conectar !=null && !conectar.isClosed()){
                conectar.close();
                JOptionPane.showMessageDialog(null, "Conexion terminada");
            }
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, "No se logro cerarr la conexion" +e.toString());
        }
    }
}


