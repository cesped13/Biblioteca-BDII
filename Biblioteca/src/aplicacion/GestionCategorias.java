/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

import baseDatos.FachadaBaseDatos;
import gui.FachadaGui;
import java.util.List;
/**
 *
 * @author alumnogreibd
 */
public class GestionCategorias {
    
    FachadaGui fgui;
    FachadaBaseDatos fbd;
    
   
    public GestionCategorias(FachadaGui fgui, FachadaBaseDatos fbd){
        this.fgui=fgui;
        this.fbd=fbd;
    }  
    
    public List<Categoria> obtenerCategorias(){
        return fbd.obtenerCategorias();
    }
    
     // Añadir nueva categoría
    public boolean anadirCategoria(String nombre, String descripcion) {
        return fbd.anadirCategoria(nombre, descripcion);
    }

    // Eliminar categoría
    public boolean eliminarCategoria(String nombre) {
        return fbd.eliminarCategoria(nombre);
    }
    
}
