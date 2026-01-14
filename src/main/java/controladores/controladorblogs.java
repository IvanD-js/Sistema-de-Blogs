package controladores;

import javax.swing.*;
import java.sql.*;

public class controladorblogs {

    conexion.conex objConex = new conexion.conex();
    Connection cn = objConex.estableceConexion();

    int idUsuarioActual;
    int idCategoria;
    String Contenido;

    public void setDatosUsuario(int idUsuario, int idCategoria, String contenido) {
        this.idUsuarioActual = idUsuario;
        this.idCategoria = idCategoria;
        this.Contenido = contenido;
    }

    public void publicarBlog() {

        try {

            String sql = "INSERT INTO blogs (idusuario, contenido, idcategoria) VALUES (?,?,?)";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, idUsuarioActual);
            ps.setString(2, Contenido);
            ps.setInt(3, idCategoria);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "Blog publicado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo publicar el blog.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al guardar el blog.");
        }

    }

    public void seleccionarBlogs(JTable tablaBlogs, JTextField Blog, JTextField Usuario, JTextField Contenido, JTextField Categoria) {

        int fila = tablaBlogs.getSelectedRow();
        try {
            if (fila >= 0) {

                Blog.setText(tablaBlogs.getValueAt(fila, 0).toString());
                Usuario.setText(tablaBlogs.getValueAt(fila, 1).toString());
                Contenido.setText(tablaBlogs.getValueAt(fila, 2).toString());
                Categoria.setText(tablaBlogs.getValueAt(fila, 3).toString());

            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar" + e.toString());

        }

    }

    public void eliminarBlogs(JTextField Blog) {

        conexion.conex objConexion = new conexion.conex();
        modelos.modeloblogs objBlogs = new modelos.modeloblogs();

        String consulta = "delete from blogs where idblog = ? ";

        try {

            if (Blog.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Por favor selecciona un blog de la tabla para eliminar.");
                return;
            }

            objBlogs.setIdblog(Integer.parseInt(Blog.getText()));

            CallableStatement cs = objConexion.estableceConexion().prepareCall(consulta);

            cs.setInt(1, objBlogs.getIdblog());

            cs.execute();

            JOptionPane.showMessageDialog(null, "Se elimino correctamente");
        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Error al eliminar" + e.toString());

        } finally {

            objConexion.cerrarConexion();
        }
    }

    public void seleccionarBlogsTerror(JTable tablaTerror, JTextField Blog, JTextField Usuario, JTextField Contenido, JTextField Categoria) {

        int fila = tablaTerror.getSelectedRow();
        try {
            if (fila >= 0) {

                Blog.setText(tablaTerror.getValueAt(fila, 0).toString());
                Usuario.setText(tablaTerror.getValueAt(fila, 1).toString());
                Contenido.setText(tablaTerror.getValueAt(fila, 2).toString());
                Categoria.setText(tablaTerror.getValueAt(fila, 3).toString());

            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar" + e.toString());

        }

    }

    public void eliminarBlogsTerror(JTextField Blog) {

        conexion.conex objConexion = new conexion.conex();
        modelos.modeloblogs objBlogs = new modelos.modeloblogs();

        String consulta = "delete from blogs where idblog = ? ";

        try {

            if (Blog.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Por favor selecciona un blog de la tabla para eliminar.");
                return;
            }

            objBlogs.setIdblog(Integer.parseInt(Blog.getText()));

            CallableStatement cs = objConexion.estableceConexion().prepareCall(consulta);

            cs.setInt(1, objBlogs.getIdblog());

            cs.execute();

            JOptionPane.showMessageDialog(null, "Se elimino correctamente");
        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Error al eliminar" + e.toString());

        } finally {

            objConexion.cerrarConexion();
        }
    }

    public void seleccionarBlogsAmor(JTable tablaAmor, JTextField Blog, JTextField Usuario, JTextField Contenido, JTextField Categoria) {

        int fila = tablaAmor.getSelectedRow();
        try {
            if (fila >= 0) {

                Blog.setText(tablaAmor.getValueAt(fila, 0).toString());
                Usuario.setText(tablaAmor.getValueAt(fila, 1).toString());
                Contenido.setText(tablaAmor.getValueAt(fila, 2).toString());
                Categoria.setText(tablaAmor.getValueAt(fila, 3).toString());

            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar" + e.toString());

        }

    }

    public void eliminarBlogsAmor(JTextField Blog) {

        conexion.conex objConexion = new conexion.conex();
        modelos.modeloblogs objBlogs = new modelos.modeloblogs();

        String consulta = "delete from blogs where idblog = ? ";

        try {

            if (Blog.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Por favor selecciona un blog de la tabla para eliminar.");
                return;
            }

            objBlogs.setIdblog(Integer.parseInt(Blog.getText()));

            CallableStatement cs = objConexion.estableceConexion().prepareCall(consulta);

            cs.setInt(1, objBlogs.getIdblog());

            cs.execute();

            JOptionPane.showMessageDialog(null, "Se elimino correctamente");
        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Error al eliminar" + e.toString());

        } finally {

            objConexion.cerrarConexion();
        }
    }

    public void seleccionarBlogsFantasia(JTable tablaFantasia, JTextField Blog, JTextField Usuario, JTextField Contenido, JTextField Categoria) {

        int fila = tablaFantasia.getSelectedRow();
        try {
            if (fila >= 0) {

                Blog.setText(tablaFantasia.getValueAt(fila, 0).toString());
                Usuario.setText(tablaFantasia.getValueAt(fila, 1).toString());
                Contenido.setText(tablaFantasia.getValueAt(fila, 2).toString());
                Categoria.setText(tablaFantasia.getValueAt(fila, 3).toString());

            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar" + e.toString());

        }

    }

    public void eliminarBlogsFantasia(JTextField Blog) {

        conexion.conex objConexion = new conexion.conex();
        modelos.modeloblogs objBlogs = new modelos.modeloblogs();

        String consulta = "delete from blogs where idblog = ? ";

        try {

            if (Blog.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Por favor selecciona un blog de la tabla para eliminar.");
                return;
            }

            objBlogs.setIdblog(Integer.parseInt(Blog.getText()));

            CallableStatement cs = objConexion.estableceConexion().prepareCall(consulta);

            cs.setInt(1, objBlogs.getIdblog());

            cs.execute();

            JOptionPane.showMessageDialog(null, "Se elimino correctamente");
        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Error al eliminar" + e.toString());

        } finally {

            objConexion.cerrarConexion();
        }
    }
}
