import dao.CursoDAO;

public class Main {
    public static void main(String[] args) {
        CursoDAO cursoDAO = new CursoDAO();
        System.out.println(cursoDAO.obtenerCurso(5));
    }
}