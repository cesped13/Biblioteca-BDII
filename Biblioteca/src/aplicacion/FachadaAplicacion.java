/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package aplicacion;

import java.util.List;


/**
 *
 * @author basesdatos
 */
public class FachadaAplicacion {
    gui.FachadaGui fgui;
    baseDatos.FachadaBaseDatos fbd;
    GesionLibros cl;
    GestionUsuarios cu;
    GestionCategorias cc;
    GestionPrestamos cp;
    
    
 public FachadaAplicacion(){
   fgui=new gui.FachadaGui(this);
   fbd= new baseDatos.FachadaBaseDatos(this);
   cl= new GesionLibros(fgui, fbd);
   cu= new GestionUsuarios(fgui, fbd);
   cc= new GestionCategorias(fgui, fbd);
   cp= new GestionPrestamos(fgui, fbd);
 }

 public static void main(String args[]) {
     FachadaAplicacion fa;
     
     fa= new FachadaAplicacion();
     fa.iniciaInterfazUsuario();
 }
 
 public void iniciaInterfazUsuario(){
     fgui.iniciaVista();
 }

 public void muestraExcepcion(String e){
     fgui.muestraExcepcion(e);
 }
 
public java.util.List<Libro> obtenerLibros(Integer id, String titulo, String isbn, String autor){
  return cl.obtenerLibros(id, titulo,  isbn,  autor);
};

public void visualizarLibro(Integer idLibro){
 cl.visualizarLibro(idLibro);
}

public void nuevoLibro(){
 cl.nuevoLibro();
}

public Integer actualizarLibro(Libro l){
  return cl.actualizarLibro(l);
}

public void borrarLibro(Integer idLibro){
   cl.borrarLibro(idLibro);
}

public void actualizarCategoriasLibro(Integer idLibro, java.util.List<String> categorias){
 cl.actualizarCategoriasLibro(idLibro, categorias);
}

public java.util.List<Ejemplar> actualizarEjemplaresLibro(Integer idLibro, java.util.List<Ejemplar> ejemplares, java.util.List<Integer> borrar){
  return cl.actualizarEjemplaresLibro(idLibro, ejemplares, borrar);
}


public Boolean comprobarAutentificacion(String idUsuario, String clave){
  return cu.comprobarAutentificacion(idUsuario, clave);
}

    public List<Usuario> obtenerUsuarios(String id, String nombre) {
        return cu.obtenerUsuarios(id, nombre);
    }

    public void insertarUsuario(Usuario u) {
        cu.insertarUsuario(u);
    }

    public Boolean actualizarUsuario(Usuario usuario) {
        // Aquí iría la lógica para actualizar el usuario en la base de datos
        // Por ejemplo, llamando a un método de un DAO que haga la actualización en la base de datos
        return cu.actualizarUsuario(usuario);
    }
    
    /*
    public boolean tienePrestamosActivos(Usuario usuario) {
        return cu.tienePrestamosActivos(usuario);
    }*/

    public boolean borrarUsuario(String idUsuario) {
        return cu.borrarUsuario(idUsuario);
    }

    
    public List<Categoria> obtenerCategorias() {
        return cc.obtenerCategorias();
    }
    // VCat --> FachadaApp --> GestionCat --> FachadaBases --> DAOCat
    
    //insertarCategoria(nombre, descripcion);
    public boolean insertarCategoria(String nombre, String descripcion){
        return cc.anadirCategoria(nombre, descripcion);
    }
    //borrarCategoria(categoriaSeleccionada);
    public boolean borrarCategoria(String categoriaSeleccionada){
        return cc.eliminarCategoria(categoriaSeleccionada);
    }
    
    public boolean registrarPrestamo(String idUsuario, Integer idLibro){
        return cp.registrarPrestamo(idUsuario, idLibro);
    }

}
