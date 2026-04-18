/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;
import java.sql.*;

/**
 *
 * @author alumnogreibd
 */
public class DAOPrestamos extends AbstractDAO {
    
    public DAOPrestamos (Connection conexion, aplicacion.FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }
    
    public boolean registrarPrestamo(String idUsuario, Integer idLibro){
        
        
        Connection con=this.getConexion();
        String insertar = "INSERT INTO prestamos (id_usuario, id_libro, num_ejemplar, fecha_prestamo) VALUES (?, ?, 1, CURRENT_DATE)";

        try (PreparedStatement stm=con.prepareStatement(insertar)) {
            stm.setString(1, idUsuario);
            stm.setInt(2, idLibro);

            int filas = stm.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            System.out.println("Error insertando préstamo: " + e.getMessage());
            return false;
        }
    }

    public boolean tienePrestamosVencidos(String idUsuario) {
    boolean tieneVencidos = false;
    Connection conexion=this.getConexion();
    String consulta = "SELECT COUNT(*) FROM prestamos WHERE id_usuario = ? AND fecha_devolucion IS NULL AND fecha_prestamo < (CURRENT_DATE - INTERVAL '30 days')";

    try (PreparedStatement stm = conexion.prepareStatement(consulta)) {
        stm.setString(1, idUsuario);
        ResultSet rs = stm.executeQuery();

        if (rs.next() && rs.getInt(1) > 0) {
            tieneVencidos = true;
        }
    } catch (SQLException e) {
        System.out.println("Error verificando préstamos vencidos: " + e.getMessage());
    }

    return tieneVencidos;
}
    
}
