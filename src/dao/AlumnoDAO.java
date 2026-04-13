package dao;

import modelo.Alumno;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class AlumnoDAO {
    private String url = "jdbc:mysql://localhost:3307/pruebas";
    private String user = "root";
    private String password = "Brandon_01052003";

    public void insertarAlumno(Alumno a) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "insert into alumnos (nombre, edad, id_curso) values (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, a.getNombre());
            ps.setInt(2, a.getEdad());
            if (a.getCurso() != null) {
                ps.setInt(3, a.getCurso().getId());
            } else {
                ps.setNull(3, 0);
            }
            ps.setInt(3, a.getCurso().getId());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
