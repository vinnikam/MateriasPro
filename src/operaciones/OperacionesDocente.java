package operaciones;

import dto.Docente;
import persistencia.bd.ConexionesBD;
import persistencia.bd.OperacionesBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OperacionesDocente implements OperacionesBD<Docente> {
    public OperacionesDocente() {
        this.crearTabla();
    }

    private void crearTabla() {

        String sql = "CREATE TABLE IF NOT EXISTS docentes (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "nombre VARCHAR(100), " +
                "apellido VARCHAR(100), " +
                "cedula number(20), " +
                "tipoIdentificacion varchar(50), " +
                "correo VARCHAR(255))";

        try (Connection conn = ConexionesBD.obtenerConexion();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error creando tabla: " + e.getMessage());
        }

    }
    public boolean adicionar(Docente docente){
        String sql = "INSERT INTO docentes (nombre,apellido, cedula, correo, tipoIdentificacion) " +
                " VALUES (?, ?, ? , ?, ?)";

        try (Connection conn = ConexionesBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, docente.getNombre());
            pstmt.setString(2, docente.getApellido());
            pstmt.setLong(3, docente.getCedula());
            pstmt.setString(4, docente.getCorreo());
            pstmt.setString(5, docente.getTipoIdentificacion());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al guardar docente: " + e.getMessage());
        }
        return true;
    }


    @Override
    public boolean almacenar(Docente docente) {

        String sql = "INSERT INTO docentes (nombre,apellido, cedula, correo, tipoIdentificacion) " +
                " VALUES (?, ?, ? , ?, ?)";

        try (Connection conn = ConexionesBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, docente.getNombre());
            pstmt.setString(2, docente.getApellido());
            pstmt.setLong(3, docente.getCedula());
            pstmt.setString(4, docente.getCorreo());
            pstmt.setString(5, docente.getTipoIdentificacion());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al guardar docente: " + e.getMessage());
        }
        return false;
    }

    @Override
    public List<Docente> obtenerLista() {
        List<Docente> listaDocentes = new ArrayList<>();
        String sql = "SELECT nombre, apellido, cedula, correo, tipoIdentificacion FROM docentes";

        try (Connection conn = ConexionesBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                Long cedula = rs.getLong("cedula");
                String correo = rs.getString("correo");
                String tipoIdentificacion = rs.getString("tipoIdentificacion");

                listaDocentes.add(Docente.builder()
                        .nombre(nombre)
                        .apellido(apellido)
                        .cedula(cedula)
                        .correo(correo)
                        .tipoIdentificacion(tipoIdentificacion)
                        .build());
            }

        } catch (SQLException e) {
            System.out.println("Error al listar docentes: " + e.getMessage());
        }
        return listaDocentes;
    }
}
