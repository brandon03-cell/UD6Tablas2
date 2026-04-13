package dao;

import modelo.Alumno;
import modelo.Curso;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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
                ps.setNull(3, Types.INTEGER);
            }
            ps.setInt(3, a.getCurso().getId());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public List<Alumno> obtenerAlumnos() {
        List<Alumno> alumnos = new ArrayList<>();
        CursoDAO cursoDAO = new CursoDAO();
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String sql = "select * from alumnos";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                int edad = rs.getInt("edad");
                int id_curso = rs.getInt("id_curso");
                Curso c = cursoDAO.obtenerCurso(id_curso);
                Alumno a = new Alumno(id, nombre, edad, c);
                alumnos.add(a);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return alumnos;
    }
}
