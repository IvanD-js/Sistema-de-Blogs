
package modelos;


public class Categoria {
    
    int idcategoria;
    String nombre;

    public Categoria(int idcategoria, String nombre) {
        this.idcategoria = idcategoria;
        this.nombre = nombre;
    }
    
    @Override
    public String toString() {
        return nombre;
    }
    
    public int getIdcategoria() {
        return idcategoria;
    }
    
}
