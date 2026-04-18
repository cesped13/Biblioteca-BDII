/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

import baseDatos.FachadaBaseDatos;
import gui.FachadaGui;

/**
 *
 * @author alumnogreibd
 */
public class GestionPrestamos {
    
    FachadaGui fgui;
    FachadaBaseDatos fbd;
    
   
    public GestionPrestamos(FachadaGui fgui, FachadaBaseDatos fbd){
        this.fgui=fgui;
        this.fbd=fbd;
    }
    
    public boolean registrarPrestamo(String idUsuario, Integer idLibro){
        if (fbd.tienePrestamosVencidos(idUsuario)) {
            return false; // Bloquear préstamo si hay vencidos
        }
        return fbd.registrarPrestamo(idUsuario, idLibro);
        
    }
}
