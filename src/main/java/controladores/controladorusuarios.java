
package controladores;


import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


public class controladorusuarios {
    
      
    
    public void agregarUsuarios(JTable tablaUsuarios){
        conexion.conex objConexion = new conexion.conex();
        
         modelos.modelousuarios objUsuarios = new modelos.modelousuarios();
         
         DefaultTableModel modelo = new DefaultTableModel();
         
         String sql= "select usuarios.idusuario, usuarios.nombre, usuarios.apellido, usuarios.correo, usuarios.contraseña, usuarios.tipo from usuarios;";
         
         modelo.addColumn("idusuario");
          modelo.addColumn("nombre");
           modelo.addColumn("apellido");
           modelo.addColumn("correo");
            modelo.addColumn("contraseña");
              modelo.addColumn("tipo");
              
              tablaUsuarios.setModel(modelo);
              
              try{
                  Statement st= objConexion.estableceConexion().createStatement();
                  ResultSet rs = st.executeQuery(sql);
                  
                  while(rs.next()){
                      
                      objUsuarios.setIdusuario(rs.getInt("idusuario"));
                      objUsuarios.setNombre(rs.getString("nombre"));
                      objUsuarios.setApellido(rs.getString("apellido"));
                      objUsuarios.setCorreo(rs.getString("correo"));
                      objUsuarios.setContraseña(rs.getString("contraseña"));
                      objUsuarios.setTipo(rs.getString("tipo"));
                      
                      modelo.addRow(new Object[] {objUsuarios.getIdusuario(),objUsuarios.getNombre(),objUsuarios.getApellido(),objUsuarios.getCorreo(),objUsuarios.getContraseña(),objUsuarios.getTipo()});
                      
                  }
                  
                  
                  
                  tablaUsuarios.setModel(modelo);
              } catch(Exception e){
                  JOptionPane.showMessageDialog(null,"Error al mostrar usuarios" +e.toString());
              }
              finally{
                  objConexion.cerrarConexion();
              }       
    }
        
        
    public void mostrarUsuarios(JTextField Usuario,JTextField Nombre, JTextField Apellido, JTextField Correo, JTextField Contraseña, JTextField Tipo){
        
        conexion.conex objConexion = new conexion.conex();
        
        modelos.modelousuarios objUsuarios = new modelos.modelousuarios();

        String consulta = "insert into usuarios (nombre, apellido, correo, contraseña, tipo) VALUES (?,?,?,?,?)";
        
       try{
           
           //objUsuarios.setIdusuario(Usuario.getText());
           objUsuarios.setNombre(Nombre.getText());
           objUsuarios.setApellido(Apellido.getText());
           objUsuarios.setCorreo(Correo.getText());
           objUsuarios.setContraseña(Contraseña.getText());
           objUsuarios.setTipo(Tipo.getText());
           
           CallableStatement cs = objConexion.estableceConexion().prepareCall(consulta);
           
          // cs.setString(1, objUsuarios.getUsuario());
           cs.setString(1, objUsuarios.getNombre());
           cs.setString(2, objUsuarios.getApellido());
           cs.setString(3, objUsuarios.getCorreo());
           cs.setString(4, objUsuarios.getContraseña());
           cs.setString(5, objUsuarios.getTipo());

           
           cs.execute();
           JOptionPane.showMessageDialog(null, "Usuario agregado exitosamente");
           
       } catch(Exception e){
           JOptionPane.showMessageDialog(null, "Error al guardar usuario");
       }
       finally{
           objConexion.cerrarConexion();
       }
    }
    
    
    public void seleccionar (JTable tablaUsuarios, JTextField Usuario, JTextField Nombre, JTextField Apellido, JTextField Correo, JTextField Contraseña, JTextField Tipo){
      
        int fila = tablaUsuarios.getSelectedRow();
        try{
            if(fila >= 0){
            
           Usuario.setText(tablaUsuarios.getValueAt(fila,0).toString());
            Nombre.setText(tablaUsuarios.getValueAt(fila,1).toString());
             Apellido.setText(tablaUsuarios.getValueAt(fila,2).toString());
              Correo.setText(tablaUsuarios.getValueAt(fila,3).toString());
              Contraseña.setText(tablaUsuarios.getValueAt(fila,4).toString());
               Tipo.setText(tablaUsuarios.getValueAt(fila,5).toString());
               
            }
        } catch(Exception e){
            JOptionPane.showMessageDialog(null,"Error al seleccionar" + e.toString());
            
        }
        
    }
    
    public void modificarUsuarios(JTextField Usuario, JTextField Nombre, JTextField Apellido, JTextField Correo, JTextField Contraseña, JTextField Tipo){
        
        conexion.conex objConexion = new conexion.conex();
        modelos.modelousuarios objUsuarios = new modelos.modelousuarios();
        
        String consulta = "UPDATE usuarios SET usuarios.nombre=?, usuarios.apellido=?, usuarios.correo=?, usuarios.contraseña = ?, usuarios.tipo = ? where usuarios.idusuario=?;";
        
        try{
            objUsuarios.setIdusuario(Integer.parseInt(Usuario.getText()));
            objUsuarios.setNombre(Nombre.getText());
            objUsuarios.setApellido(Apellido.getText());
            objUsuarios.setCorreo(Correo.getText());
            objUsuarios.setContraseña(Contraseña.getText());
            objUsuarios.setTipo(Tipo.getText());
            
            CallableStatement cs = objConexion.estableceConexion().prepareCall(consulta);
            
            
            cs.setString(1, objUsuarios.getNombre());
            cs.setString(2, objUsuarios.getApellido());
            cs.setString(3, objUsuarios.getCorreo());
            cs.setString(4, objUsuarios.getContraseña());
            cs.setString(5, objUsuarios.getTipo());
            cs.setInt(6, objUsuarios.getIdusuario());
           
            cs.execute();
           
           JOptionPane.showMessageDialog(null, "Se modifico exitosamente");
            
        } catch(Exception e){
             JOptionPane.showMessageDialog(null, "Error al modificar");
        }
        finally{
            objConexion.cerrarConexion();
        }
    }
        

    public void limpiarCampos(JTextField Usuario, JTextField Nombre, JTextField Apellido, JTextField Correo, JTextField Contraseña, JTextField Tipo){
        
        //ID.setText("");
        Usuario.setText("");
        Nombre.setText("");
        Apellido.setText("");
        Correo.setText("");
        Contraseña.setText("");
        Tipo.setText("");
        //Direccion.setText("");
        //Tipousuario.setText("");
    }
    
    
    public void eliminarUsuarios(JTextField Usuario){
        
        conexion.conex objConexion = new conexion.conex();
        modelos.modelousuarios objUsuarios = new modelos.modelousuarios();
        
        String consulta = "delete from usuarios where usuarios.idusuario=?;";
        
        try{
            
            objUsuarios.setIdusuario(Integer.parseInt(Usuario.getText()));
            
            CallableStatement cs = objConexion.estableceConexion().prepareCall(consulta);
            
            cs.setInt(1, objUsuarios.getIdusuario());
            
            cs.execute();
            
            JOptionPane.showMessageDialog(null,"Se elimino correctamente");
        } catch(Exception e){
            
            JOptionPane.showMessageDialog(null,"Error al eliminar" +e.toString());
            
        }
        finally{
            
            objConexion.cerrarConexion();
        }
    }
    
}

    


