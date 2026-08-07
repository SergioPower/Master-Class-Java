package repository;

import model.Curso;

import java.sql.SQLException;
import java.util.List;

public interface CursoRepository<T> {
    List<T> listar() throws SQLException;
    List<T> porNombre(String nombre) throws SQLException;
}
