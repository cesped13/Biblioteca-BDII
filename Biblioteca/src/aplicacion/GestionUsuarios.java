/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package aplicacion;
import gui.FachadaGui;
import baseDatos.FachadaBaseDatos;
import java.util.List;
/**
 *
 * @author basesdatos
 */
public class GestionUsuarios {
     
    FachadaGui fgui;
    FachadaBaseDatos fbd;
    
   
    public GestionUsuarios(FachadaGui fgui, FachadaBaseDatos fbd){
     this.fgui=fgui;
     this.fbd=fbd;
    }  
    
    
  public Boolean comprobarAutentificacion(String idUsuario, String clave){
      Usuario u;

      u=fbd.validarUsuario(idUsuario, clave);
      if (u!=null){
          return u.getTipoUsuario()==TipoUsuario.Administrador;
      } else return false;
  }

    List<Usuario> obtenerUsuarios(String id, String nombre) {
        return fbd.obtenerUsuarios(id, nombre);
    }
    
    public void insertarUsuario(Usuario u) {
        fbd.insertarUsuario(u);
    }

    public Boolean actualizarUsuario(Usuario usuario) {
        return fbd.actualizarUsuario(usuario);
    }
    
    /*
    public boolean tienePrestamosActivos(Usuario usuario) {
        // Verificamos si el usuario tiene préstamos activos en la base de datos
        return fbd.tienePrestamosActivos(usuario);
    }*/

    public boolean borrarUsuario(String idUsuario) {
        return fbd.borrarUsuario(idUsuario);
    }

  
}
