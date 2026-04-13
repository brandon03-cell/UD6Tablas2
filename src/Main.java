import dao.AlumnoDAO;
import dao.CursoDAO;
import modelo.Alumno;
import modelo.Curso;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        obtenerAlumnosDeCursoPorId();
    }

    public static void obtenerCurso(){
        CursoDAO cursoDAO = new CursoDAO();
        System.out.println(cursoDAO.obtenerCurso(1));
    }

    public static void insertarCurso(){
        CursoDAO cursoDAO = new CursoDAO();
        Curso c = new Curso(0, "BBDD");
        cursoDAO.insetarCurso(c);
    }

    public static void insertarAlumno(){
        CursoDAO cursoDAO = new CursoDAO();
        Curso c = new Curso(3, "BBDD");
        Alumno a = new Alumno(0, "Brandon", 22, c);
        AlumnoDAO alumnoDAO = new AlumnoDAO();
        alumnoDAO.insertarAlumno(a);
    }

    public static void obtenerAlumnos() {
        CursoDAO cursoDAO = new CursoDAO();
        AlumnoDAO alumnoDAO = new AlumnoDAO();
        //System.out.println(alumnoDAO.obtenerAlumnos());
        //List<Alumno> alumnos = alumnoDAO.obtenerAlumnos();
        //for (Alumno alumno : alumnos) {
        //    System.out.println(alumno.getNombre() + " matriculado en " +
        //            (alumno.getCurso() != null ? alumno.getCurso().getNombre();

    }

    public static void obtenerAlumnosDeCursoPorId() {
        CursoDAO cursoDAO = new CursoDAO();
        AlumnoDAO alumnoDAO = new AlumnoDAO();
        System.out.println(cursoDAO.obtenerAlumnosDeCursoPorId(1));
    }
}