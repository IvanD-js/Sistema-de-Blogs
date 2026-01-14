package formularios;

import modelos.Categoria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Usuarios extends javax.swing.JFrame {

    conexion.conex objConexion = new conexion.conex();
    Connection cn = objConexion.estableceConexion();

    int idUsuario; //id del usuario actual

    public Usuarios(int idUsuario) {
        initComponents();
        this.idUsuario = idUsuario; //id del usuario actual
        cargarCategorias();
    }

    private Usuarios() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void cargarCategorias() {

        try {
            String sql = "SELECT idcategoria, nombre FROM categorias";
            PreparedStatement stmt = cn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("idcategoria");
                String nombre = rs.getString("nombre");
                comboCategorias.addItem(new Categoria(id, nombre));

            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar categorías: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        panelUsuarios = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        bttSalir = new javax.swing.JButton();
        panelBlog = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtEscribir = new javax.swing.JTextArea();
        bttPublicar = new javax.swing.JButton();
        bttMisBlogs = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        bttRegresar = new javax.swing.JButton();
        comboCategorias = new javax.swing.JComboBox<>();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        bttTerror = new javax.swing.JButton();
        bttAmor = new javax.swing.JButton();
        bttFantasia = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Panel de Usuarios");

        panelUsuarios.setBackground(new java.awt.Color(204, 255, 204));
        panelUsuarios.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Panel De Usuarios", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 18))); // NOI18N
        panelUsuarios.setForeground(new java.awt.Color(255, 102, 0));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Arial Black", 1, 30)); // NOI18N
        jLabel1.setText("MyBlogs");
        jLabel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        bttSalir.setBackground(new java.awt.Color(0, 255, 204));
        bttSalir.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        bttSalir.setText("Salir");
        bttSalir.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));
        bttSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bttSalirMouseClicked(evt);
            }
        });

        txtEscribir.setBackground(new java.awt.Color(0, 204, 204));
        txtEscribir.setColumns(20);
        txtEscribir.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        txtEscribir.setRows(5);
        jScrollPane1.setViewportView(txtEscribir);

        javax.swing.GroupLayout panelBlogLayout = new javax.swing.GroupLayout(panelBlog);
        panelBlog.setLayout(panelBlogLayout);
        panelBlogLayout.setHorizontalGroup(
            panelBlogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBlogLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 587, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );
        panelBlogLayout.setVerticalGroup(
            panelBlogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBlogLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        bttPublicar.setBackground(new java.awt.Color(0, 255, 204));
        bttPublicar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        bttPublicar.setText("Publicar Blog");
        bttPublicar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bttPublicar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bttPublicarActionPerformed(evt);
            }
        });

        bttMisBlogs.setBackground(new java.awt.Color(0, 255, 204));
        bttMisBlogs.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        bttMisBlogs.setText("Blogs Publicados");
        bttMisBlogs.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bttMisBlogs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bttMisBlogsActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel3.setText("Seleccionar una categoria de publicacion");

        bttRegresar.setBackground(new java.awt.Color(0, 255, 204));
        bttRegresar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        bttRegresar.setIcon(new javax.swing.ImageIcon("D:\\Descargas\\flecha.jpg")); // NOI18N
        bttRegresar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        comboCategorias.setBackground(new java.awt.Color(0, 255, 204));
        comboCategorias.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        javax.swing.GroupLayout panelUsuariosLayout = new javax.swing.GroupLayout(panelUsuarios);
        panelUsuarios.setLayout(panelUsuariosLayout);
        panelUsuariosLayout.setHorizontalGroup(
            panelUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelUsuariosLayout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(panelUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelUsuariosLayout.createSequentialGroup()
                        .addGroup(panelUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(bttMisBlogs, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(panelBlog, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelUsuariosLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(comboCategorias, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(14, 14, 14))
                    .addGroup(panelUsuariosLayout.createSequentialGroup()
                        .addComponent(bttPublicar, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(bttRegresar)
                        .addGap(47, 47, 47))
                    .addGroup(panelUsuariosLayout.createSequentialGroup()
                        .addGap(221, 221, 221)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(bttSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28))))
        );
        panelUsuariosLayout.setVerticalGroup(
            panelUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelUsuariosLayout.createSequentialGroup()
                .addGroup(panelUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelUsuariosLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel1))
                    .addComponent(bttSalir))
                .addGap(18, 18, 18)
                .addComponent(bttMisBlogs)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(comboCategorias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelBlog, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelUsuariosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(bttPublicar)
                    .addComponent(bttRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(69, 69, 69))
        );

        jPanel1.setBackground(new java.awt.Color(0, 255, 204));
        jPanel1.setForeground(new java.awt.Color(255, 102, 0));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel2.setText("Categorias");

        bttTerror.setBackground(new java.awt.Color(0, 204, 204));
        bttTerror.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        bttTerror.setText("Terror");
        bttTerror.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bttTerror.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bttTerrorActionPerformed(evt);
            }
        });

        bttAmor.setBackground(new java.awt.Color(0, 204, 204));
        bttAmor.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        bttAmor.setText("Amor");
        bttAmor.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bttAmor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bttAmorActionPerformed(evt);
            }
        });

        bttFantasia.setBackground(new java.awt.Color(0, 204, 204));
        bttFantasia.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        bttFantasia.setText("Fantasia");
        bttFantasia.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bttFantasia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bttFantasiaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(89, 89, 89)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(bttFantasia, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bttTerror, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(bttAmor, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(95, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(bttTerror)
                .addGap(18, 18, 18)
                .addComponent(bttAmor)
                .addGap(18, 18, 18)
                .addComponent(bttFantasia)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jButton1.setText("jButton1");

        jLabel5.setIcon(new javax.swing.ImageIcon("D:\\Descargas\\LogoVerde.jpg")); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(panelUsuarios, javax.swing.GroupLayout.PREFERRED_SIZE, 525, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bttSalirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bttSalirMouseClicked

        System.exit(0);
    }//GEN-LAST:event_bttSalirMouseClicked

    private void bttMisBlogsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bttMisBlogsActionPerformed

        formularios.MisBlogs ventana = new formularios.MisBlogs();// pasa el ID actual
        ventana.setVisible(true);
    }//GEN-LAST:event_bttMisBlogsActionPerformed

    private void bttPublicarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bttPublicarActionPerformed

        controladores.controladorblogs obj = new controladores.controladorblogs();

        Categoria categoriaSeleccionada = (Categoria) comboCategorias.getSelectedItem();
        int idCategoria = categoriaSeleccionada.getIdcategoria();
        String contenido = txtEscribir.getText().trim();

        int idUsuario = this.idUsuario;

        if (contenido.isEmpty() || comboCategorias == null) {
            JOptionPane.showMessageDialog(this, "Escribe un blog y una categoria para publicarlo.");
            return;
        }

        obj.setDatosUsuario(idUsuario, idCategoria, contenido);
        obj.publicarBlog();
        txtEscribir.setText("");

    }//GEN-LAST:event_bttPublicarActionPerformed

    private void bttTerrorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bttTerrorActionPerformed

        categoriaterror ventana = new categoriaterror();
        ventana.setVisible(true);

    }//GEN-LAST:event_bttTerrorActionPerformed

    private void bttAmorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bttAmorActionPerformed
        categoriaamor ventana = new categoriaamor();
        ventana.setVisible(true);
    }//GEN-LAST:event_bttAmorActionPerformed

    private void bttFantasiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bttFantasiaActionPerformed
        categoriafantasia ventana = new categoriafantasia();
        ventana.setVisible(true);
    }//GEN-LAST:event_bttFantasiaActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Usuarios().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bttAmor;
    private javax.swing.JButton bttFantasia;
    private javax.swing.JButton bttMisBlogs;
    private javax.swing.JButton bttPublicar;
    private javax.swing.JButton bttRegresar;
    private javax.swing.JButton bttSalir;
    private javax.swing.JButton bttTerror;
    private javax.swing.JComboBox<modelos.Categoria> comboCategorias;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JPanel panelBlog;
    private javax.swing.JPanel panelUsuarios;
    private javax.swing.JTextArea txtEscribir;
    // End of variables declaration//GEN-END:variables

}
