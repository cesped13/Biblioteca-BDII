/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package baseDatos;
import aplicacion.Usuario;
import aplicacion.TipoUsuario;
import java.sql.*;
import java.util.List;
/**
 *
 * @author basesdatos
 */
public class DAOUsuarios extends AbstractDAO {

   public DAOUsuarios (Connection conexion, aplicacion.FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }

    public Usuario validarUsuario(String idUsuario, String clave){
        Usuario resultado=null;
        Connection con;
        PreparedStatement stmUsuario=null;
        ResultSet rsUsuario;

        con=this.getConexion();

        try {
        stmUsuario=con.prepareStatement("select id_usuario, clave, nombre, direccion, email, tipo_usuario "+
                                        "from usuario "+
                                        "where id_usuario = ? and clave = ?");
        stmUsuario.setString(1, idUsuario);
        stmUsuario.setString(2, clave);
        rsUsuario=stmUsuario.executeQuery();
        if (rsUsuario.next())
        {
            resultado = new Usuario(rsUsuario.getString("id_usuario"), rsUsuario.getString("clave"),
                                      rsUsuario.getString("nombre"), rsUsuario.getString("direccion"),
                                      rsUsuario.getString("email"), TipoUsuario.valueOf(rsUsuario.getString("tipo_usuario")));

        }
        } catch (SQLException e){
          System.out.println(e.getMessage());
          this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        }finally{
          try {stmUsuario.close();} catch (SQLException e){System.out.println("Imposible cerrar cursores");}
        }
        return resultado;
    }

    List<Usuario> obtenerUsuario(String id, String nombre) {
        java.util.List<Usuario> resultado = new java.util.ArrayList<Usuario>();
        Usuario usuarioActual;
        Connection con;
        PreparedStatement stmUsuarios=null;
        ResultSet rsUsuarios;

        con=this.getConexion();
        
        String consulta = "select id_usuario, nombre, clave, email, direccion, tipo_usuario " +
                                         "from usuario ";
        if (!id.isEmpty()){
            consulta = consulta + " where id_usuario like '%"+id+"%' ";
            if (!nombre.isEmpty()){
                consulta = consulta + " AND nombre like '%"+nombre+"%' ";
            }
        }
        else{
            if (!nombre.isEmpty()){
                consulta = consulta + " where nombre like '%"+nombre+"%' ";
            }
        }
        
        try  {
            stmUsuarios=con.prepareStatement(consulta);
            rsUsuarios=stmUsuarios.executeQuery();
            while (rsUsuarios.next())
            {
                usuarioActual = new Usuario(rsUsuarios.getString("id_usuario"), rsUsuarios.getString("clave"),
                                          rsUsuarios.getString("nombre"), rsUsuarios.getString("direccion"),
                                          rsUsuarios.getString("email"), TipoUsuario.valueOf(rsUsuarios.getString("tipo_usuario")));
                resultado.add(usuarioActual);
            }

        } catch (SQLException e){
          System.out.println(e.getMessage());
          this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        }finally{
          try {stmUsuarios.close();} catch (SQLException e){System.out.println("Imposible cerrar cursores");}
        }
        return resultado;
    }
    
    public void insertarUsuario(Usuario u) {
        Connection con;
        PreparedStatement stmUsuario = null;

        con = this.getConexion();

        try {
            stmUsuario = con.prepareStatement("INSERT INTO usuario (id_usuario, clave, nombre, direccion, email, tipo_usuario) VALUES (?, ?, ?, ?, ?, ?)");
            stmUsuario.setString(1, u.getIdUsuario());
            stmUsuario.setString(2, u.getClave());
            stmUsuario.setString(3, u.getNombre());
            stmUsuario.setString(4, u.getDireccion());
            stmUsuario.setString(5, u.getEmail());
            stmUsuario.setString(6, u.getTipoUsuario().toString());

            stmUsuario.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion("Error al insertar usuario: " + e.getMessage());
        } finally {
            try {
                if (stmUsuario != null) stmUsuario.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
        }
    }

    public Boolean actualizarUsuario(Usuario usuario) {
        Connection con;
        PreparedStatement stmUsuario = null;

        con = this.getConexion();

        try {
            stmUsuario = con.prepareStatement("UPDATE usuario SET clave = ?, nombre = ?, direccion = ?, email = ?, tipo_usuario = ? WHERE id_usuario = ?");
            stmUsuario.setString(1, usuario.getClave());
            stmUsuario.setString(2, usuario.getNombre());
            stmUsuario.setString(3, usuario.getDireccion());
            stmUsuario.setString(4, usuario.getEmail());
            stmUsuario.setString(5, usuario.getTipoUsuario().name()); // Convertir Enum a String
            stmUsuario.setString(6, usuario.getIdUsuario());

            stmUsuario.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        } finally {
            try {
                if (stmUsuario != null) stmUsuario.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
        }
        return true;
    }
    /*
    public boolean borrarUsuario(String idUsuarioAdmin, Usuario usuario) {
        Connection con;
        PreparedStatement stmUsuario = null;
        PreparedStatement stmPrestamos = null;
        ResultSet rsPrestamos;

        con = this.getConexion();

        try {
            // Verificar que el usuario que intenta borrar sea un administrador
            PreparedStatement stmAdmin = con.prepareStatement("SELECT tipo_usuario FROM usuario WHERE id_usuario = ?");
            stmAdmin.setString(1, idUsuarioAdmin);
            ResultSet rsAdmin = stmAdmin.executeQuery();
            if (!rsAdmin.next() || !rsAdmin.getString("tipo_usuario").equals("Administrador")) {
                this.getFachadaAplicacion().muestraExcepcion("No tienes permisos para borrar usuarios.");
                return false;
            }

            // Verificar si el usuario tiene préstamos activos
            stmPrestamos = con.prepareStatement("SELECT COUNT(*) FROM prestamos WHERE id_usuario = ?");
            stmPrestamos.setString(1, usuario.getIdUsuario());
            rsPrestamos = stmPrestamos.executeQuery();

            if (rsPrestamos.next() && rsPrestamos.getInt(1) > 0) {
                this.getFachadaAplicacion().muestraExcepcion("No se puede borrar el usuario, tiene préstamos activos.");
                return false;
            }

            // Si no tiene préstamos activos, proceder a borrarlo
            stmUsuario = con.prepareStatement("DELETE FROM usuario WHERE id_usuario = ?");
            stmUsuario.setString(1, usuario.getIdUsuario());
            int filasAfectadas = stmUsuario.executeUpdate();

            return filasAfectadas > 0; // Retorna true si se eliminó correctamente

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion("Error al borrar usuario: " + e.getMessage());
            return false;
        } finally {
            try {
                if (stmUsuario != null) stmUsuario.close();
                if (stmPrestamos != null) stmPrestamos.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
        }
    }
    */
    
    public boolean borrarUsuario(String idUsuario) {
        Connection con;
        PreparedStatement stmCheckPrestamos = null;
        PreparedStatement stmDeleteUsuario = null;
        ResultSet rsPrestamos;
        boolean resultado = false;

        con = this.getConexion();

        try {
            // Verificar si el usuario tiene préstamos activos
            stmCheckPrestamos = con.prepareStatement(
                "SELECT COUNT(*) FROM prestamos WHERE id_usuario = ? AND fecha_devolucion IS NULL"
            );
            stmCheckPrestamos.setString(1, idUsuario);
            rsPrestamos = stmCheckPrestamos.executeQuery();

            if (rsPrestamos.next() && rsPrestamos.getInt(1) > 0) {
                this.getFachadaAplicacion().muestraExcepcion("No se puede borrar el usuario porque tiene préstamos activos.");
                return false;
            }

            // Si no tiene préstamos activos, procedemos a borrarlo
            stmDeleteUsuario = con.prepareStatement("DELETE FROM usuario WHERE id_usuario = ?");
            stmDeleteUsuario.setString(1, idUsuario);
            int filasAfectadas = stmDeleteUsuario.executeUpdate();

            if (filasAfectadas > 0) {
                resultado = true;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion("Error al borrar usuario: " + e.getMessage());
        } finally {
            try {
                if (stmCheckPrestamos != null) stmCheckPrestamos.close();
                if (stmDeleteUsuario != null) stmDeleteUsuario.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
        }
        return resultado;
    }



   
}
