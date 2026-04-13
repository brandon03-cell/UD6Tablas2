import dao.CursoDAO;
import modelo.Alumno;
import modelo.Curso;

public class Main {
    public static void main(String[] args) {
        insertarAlumno();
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
        Alumno a = new Alumno
    }
}