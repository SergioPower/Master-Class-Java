package service;

import model.Curso;
import repository.CursoRepositoryImpl;


import java.sql.Connection;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class CursoServiceImpl implements CursoService {

    private CursoRepositoryImpl respositoryJdbc;

    public CursoServiceImpl(Connection connection) {
        this.respositoryJdbc = new CursoRepositoryImpl(connection);
    }

    @Override
    public List<Curso> listar() {
        try {
            return respositoryJdbc.listar();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public List<Curso> porNombre(String nombre) {
        try {
            return respositoryJdbc.porNombre(nombre);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
            return Collections.emptyList();
        }
    }
}
