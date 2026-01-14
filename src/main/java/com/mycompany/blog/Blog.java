
package com.mycompany.blog;

public class Blog {

     public static void main(String[] args) {
       conexion.conex objConex = new conexion.conex();
       objConex.estableceConexion();
       
       formularios.login objlogin = new formularios.login();
       objlogin.setVisible(true);
    } 
}
