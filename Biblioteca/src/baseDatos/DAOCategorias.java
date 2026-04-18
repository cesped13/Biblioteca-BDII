/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package baseDatos;
import aplicacion.Categoria;
import java.sql.*;
import java.util.List;
/**
 *
 * @author basesdatos
 */
public class DAOCategorias extends AbstractDAO {
   
    
    public DAOCategorias (Connection conexion, aplicacion.FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }

    public java.util.List<Categoria> consultarCategorias(){
        java.util.List<Categoria> resultado = new java.util.ArrayList<Categoria>();
        Categoria categoriaActual;
        Connection con;
        PreparedStatement stmCategorias=null;
        ResultSet rsCategorias;

        con=this.getConexion();

        try  {
        stmCategorias=con.prepareStatement("select nombre, descripcion from categoria");
        rsCategorias=stmCategorias.executeQuery();
        while (rsCategorias.next())
        {
            categoriaActual = new Categoria(rsCategorias.getString("nombre"), rsCategorias.getString("descripcion"));
            resultado.add(categoriaActual);
        }

        } catch (SQLException e){
          System.out.println(e.getMessage());
          this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        }finally{
          try {stmCategorias.close();} catch (SQLException e){System.out.println("Imposible cerrar cursores");}
        }
        return resultado;
    }
    
     // Añadir nueva categoría
    public boolean anadirCategoria(String nombre, String descripcion) {
        Connection con = this.getConexion();
        PreparedStatement stmt = null;

        try {
            // Verificamos si ya existe una categoría con el mismo nombre
            String checkQuery = "SELECT COUNT(*) FROM categoria WHERE nombre = ?";
            stmt = con.prepareStatement(checkQuery);
            stmt.setString(1, nombre);
            ResultSet rs = stmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                // La categoría ya existe
                return false;
            }

            // Si no existe, insertamos la nueva categoría
            String insertQuery = "INSERT INTO categoria (nombre, descripcion) VALUES (?, ?)";
            stmt = con.prepareStatement(insertQuery);
            stmt.setString(1, nombre);
            stmt.setString(2, descripcion);

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
            return false;
        } finally {
            try {
                if (stmt != null) {
                    stmt.close();
                }
                
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
            
        }
        
    }


    // Eliminar categoría
    public boolean eliminarCategoria(String nombre) {
        Connection con = this.getConexion();
        PreparedStatement stmt = null;

        try {
            // Intentamos eliminar la categoría con el nombre especificado
            String deleteQuery = "DELETE FROM categoria WHERE nombre = ?";
            stmt = con.prepareStatement(deleteQuery);
            stmt.setString(1, nombre);

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
            return false;
        } finally {
            try {
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
        }
    }



   

}
