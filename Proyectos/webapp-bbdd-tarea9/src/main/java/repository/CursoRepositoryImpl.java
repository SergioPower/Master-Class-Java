package repository;

import model.Curso;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoRepositoryImpl implements CursoRepository<Curso> {

    private Connection conn;

    public CursoRepositoryImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public List listar() throws SQLException {
        List<Curso> cursos = new ArrayList<>();

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM cursos")) {
            getCurso(cursos, rs);
        }
        return cursos;
    }

    @Override
    public List porNombre(String nombre) throws SQLException  {

        List<Curso> cursos = new ArrayList<>();

        try (PreparedStatement stmt = conn.prepareStatement("SELECT * FROM cursos as c WHERE c.nombre like ?")) {

            stmt.setString(1, "%" + nombre + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                getCurso(cursos, rs);
            }
        }
        return cursos;
    }

    private void getCurso(List<Curso> cursos, ResultSet rs) throws SQLException {
        while(rs.next()){
            Curso c = new Curso();
            c.setId(rs.getLong("id"));
            c.setNombre(rs.getString("nombre"));
            c.setInstructor(rs.getString("instructor"));
            c.setDuracion(rs.getDouble("duracion"));
            cursos.add(c);
        }
    }
}
